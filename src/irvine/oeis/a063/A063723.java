package irvine.oeis.a063;

import java.util.TreeMap;
import java.util.function.ToLongBiFunction;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A063723 Number of vertices in the Platonic solids (in the order tetrahedron, cube, octahedron, dodecahedron, icosahedron).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063723 extends FiniteSequence {

  /**
   * Number of edges from Euler's formula.
   * @param p sides per face
   * @param q faces per vertex
   * @return edge count
   */
  protected static int edges(final int p, final int q) {
    return 2 * p * q / (2 * p + 2 * q - p * q);
  }

  /**
   * Construct the sequence in order of increasing face count.
   * @param statistic function of the two Schlaefli parameters
   */
  protected A063723(final ToLongBiFunction<Integer, Integer> statistic) {
    super(1, FINITE, new Z[0]);
    final TreeMap<Integer, Z> values = new TreeMap<>();
    for (int p = 3; p < 6; ++p) {
      for (int q = 3; 2 * p + 2 * q > p * q; ++q) {
        values.put(2 * edges(p, q) / p, Z.valueOf(statistic.applyAsLong(p, q)));
      }
    }
    for (final Z value : values.values()) {
      add(value);
    }
  }

  /** Construct the sequence. */
  public A063723() {
    this((p, q) -> 2L * edges(p, q) / q);
  }
}
