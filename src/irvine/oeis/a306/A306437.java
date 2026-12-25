package irvine.oeis.a306;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A306437 Regular triangle read by rows where T(n,k) is the number of non-crossing set partitions of {1, ..., n} in which all blocks have size k.
 * @author Gregory Morse
 */
public class A306437 extends Triangle {

  /** Construct the sequence. */
  public A306437() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int weight = n + 1;
    final int size = k + 1;
    if (weight % size != 0) {
      return Z.ZERO;
    }
    final int blocks = weight / size;
    return Binomial.binomial(weight, blocks).divide(weight - blocks + 1L);
  }
}
