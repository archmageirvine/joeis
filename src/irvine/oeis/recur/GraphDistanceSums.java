package irvine.oeis.recur;

import irvine.math.z.Z;

/**
 * Distance sums for paths, cycles, and graphs assembled from rooted pieces.
 * @author Gregory Morse
 */
public final class GraphDistanceSums {
  private GraphDistanceSums() { }

  /**
   * Distance sum of a path.
   * @param n number of vertices
   * @return Wiener index
   */
  public static Z path(final int n) {
    return Z.valueOf(n).multiply(n - 1L).multiply(n + 1L).divide(6);
  }

  /**
   * Sum of distances from one vertex in a cycle.
   * @param n number of vertices
   * @return transmission of a vertex
   */
  public static long cycleTransmission(final int n) {
    return (n / 2L) * ((n + 1L) / 2);
  }

  /**
   * Distance sum of a cycle.
   * @param n number of vertices
   * @return Wiener index
   */
  public static Z cycle(final int n) {
    return Z.valueOf(n).multiply(cycleTransmission(n)).divide2();
  }

  /**
   * Sum distances in a Cartesian product.
   * @param p size of first graph
   * @param q size of second graph
   * @param a distance sum of first graph
   * @param b distance sum of second graph
   * @return Wiener index
   */
  public static Z product(final int p, final int q, final Z a, final Z b) {
    return a.multiply((long) q * q).add(b.multiply((long) p * p));
  }

  private static Z cycleSecondMoment(final int n) {
    final long k = n / 2L;
    final Z squares = Z.valueOf(k).multiply(k + 1).multiply(2 * k + 1).divide(3);
    return (n & 1) == 0 ? squares.subtract(k * k) : squares;
  }

  /**
   * Hyper-Wiener index of the product of two cycles.
   * @param p first cycle size
   * @param q second cycle size
   * @return half the sum of d+d^2 over unordered pairs
   */
  public static Z hyperTorus(final int p, final int q) {
    final long a = cycleTransmission(p);
    final long b = cycleTransmission(q);
    return cycleSecondMoment(p).add(a).multiply(q).add(cycleSecondMoment(q).add(b).multiply(p))
      .add(Z.valueOf(a).multiply(b).multiply2()).multiply(p).multiply(q).divide(4);
  }

  /**
   * Attach a path to a rooted graph with an edge between the roots.
   * @param vertices size of first graph
   * @param n size of path
   * @param internal distance sum in the first graph
   * @param transmission distance sum from its attachment vertex
   * @return Wiener index
   */
  public static Z attachPath(final int vertices, final int n, final Z internal, final long transmission) {
    return internal.add(path(n)).add(Z.valueOf(n).multiply(transmission))
      .add(Z.valueOf(n).multiply(n + 1L).multiply(vertices).divide2());
  }

  /**
   * Glue identical rooted graphs at their common root.
   * @param copies number of copies
   * @param size size of one graph
   * @param internal distance sum of one graph
   * @param transmission distance sum from its root
   * @return Wiener index
   */
  public static Z bouquet(final int copies, final int size, final Z internal, final long transmission) {
    return internal.multiply(copies).add(Z.valueOf(copies).multiply(copies - 1L).multiply(size - 1L).multiply(transmission));
  }

  /**
   * Attach identical rooted pieces at specified vertices of a core graph.
   * @param copies number of pieces
   * @param size size of a piece including its root
   * @param internal distance sum of a piece
   * @param transmission distance sum from a root
   * @param core sum of distances in the core between attachment vertices
   * @param hub whether to include a separate vertex adjacent to every root
   * @return Wiener index
   */
  public static Z attached(final int copies, final long size, final Z internal, final long transmission, final Z core, final boolean hub) {
    final Z indexed = internal.multiply(copies).add(core.multiply(size).multiply(size))
      .add(Z.valueOf(copies).multiply(copies - 1L).multiply(size).multiply(transmission));
    return hub ? indexed.add(Z.valueOf(size).add(transmission).multiply(copies)) : indexed;
  }
}
