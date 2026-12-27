package irvine.oeis.a368;

import irvine.math.z.Z;

/**
 * A368090 Triangle read by rows. T(n, k) = Sum_{p in P(n, k)} Product_{r in p}(r + 1), where P(n, k) are the partitions of n with length k.
 * @author Gregory Morse
 */
public class A368090 extends A368091 {

  @Override
  protected Z weight(final int part) {
    return Z.valueOf(part + 1);
  }
}
