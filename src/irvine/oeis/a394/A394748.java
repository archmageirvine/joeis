package irvine.oeis.a394;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.recur.WeightedMatchingSequence;

/**
 * A394748 a(n) is the hafnian of the 2*n X 2*n symmetric matrix defined by M[i, j] = C(2*n, (j-i) mod 2*n).
 * @author Gregory Morse
 */
public class A394748 extends WeightedMatchingSequence {

  /** Construct the sequence. */
  public A394748() {
    super(0);
  }

  @Override
  protected Z weight(final int size, final int i, final int j) {
    return Binomial.binomial(size, j - i);
  }
}
