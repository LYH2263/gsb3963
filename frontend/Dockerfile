# Build stage
FROM node:20-alpine AS builder
WORKDIR /app

# Enable npm cache and set registry
RUN npm config set registry https://registry.npmmirror.com

# Copy lock files and install dependencies
COPY package*.json ./
# In a real scenario we'd use npm ci, but for simplicity here we use install if lockfile is missing
RUN npm install

# Copy source and build
COPY . .
RUN npm run build

# Run stage
FROM nginx:alpine
COPY --from=builder /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
