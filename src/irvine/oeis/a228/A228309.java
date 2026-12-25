package irvine.oeis.a228;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A228309 The hyper-Wiener index of the odd graph O_n (n&gt;=2).
 * @author Gregory Morse
 */
public class A228309 extends AbstractSequence {

  private int mK = 0;

  /** Construct the sequence. */
  public A228309() {
    super(2);
  }

  @Override
  public Z next() {
    ++mK;
    Z total = Z.ZERO;
    for (int j = 0; j < mK; ++j) {
      final long distance = Math.min(2L * (mK - j), 2L * j + 1);
      total = total.add(Binomial.binomial(mK, j).multiply(Binomial.binomial(mK + 1L, mK - j))
        .multiply(distance).multiply(distance + 1));
    }
    return total.multiply(Binomial.binomial(2L * mK + 1, mK)).divide(4);
  }
}
