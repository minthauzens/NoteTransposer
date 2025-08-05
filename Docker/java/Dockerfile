FROM gradle:8.9-jdk21

ARG WORKDIR=/app
WORKDIR $WORKDIR

VOLUME /home/gradle/.gradle

# RUN rm -rf /workspace && ln -s /app /workspace

# Change ownership directly (no sudo)
RUN chown -R gradle:gradle /workspace || true
RUN chown -R gradle:gradle /app || true

CMD ["bash"]
