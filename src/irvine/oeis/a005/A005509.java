package irvine.oeis.a005;

import irvine.math.z.Z;

/**
 * A005509 Number of unrooted triangulations with reflection symmetry of a disk with 2 internal nodes and n+3 nodes on the boundary.
 * @author Gregory Morse
 */
public class A005509 extends A005508 {

  @Override
  protected Z count(final long k, final Z binomial, final boolean even) {
    final Z b = binomial.multiply(2 * k + 1);
    return even
      ? b.multiply(k * (k + 21) + 6).divide(k + 1).divide(k + 2).divide(k + 3)
      : b.multiply(k * (k + 20) + 24).multiply(4).divide(k + 2).divide(k + 3).divide(k + 4);
  }
}
