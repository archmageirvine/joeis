package irvine.oeis.a275;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A275679 Number of set partitions of [n] with alternating block size parities.
 * @author Gregory Morse
 */
public class A275679 extends Sequence0 {

  private final List<Z> mOdd = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mEven = new ArrayList<>(List.of(Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z odd = Z.ZERO;
    Z even = Z.ZERO;
    // The first block contains 1. The next block must have the opposite parity.
    for (int k = 1; k <= mN; ++k) {
      final Z choices = Binomial.binomial(mN - 1, k - 1);
      if ((k & 1) == 0) {
        even = even.add(choices.multiply(mOdd.get(mN - k)));
      } else {
        odd = odd.add(choices.multiply(mEven.get(mN - k)));
      }
    }
    mOdd.add(odd);
    mEven.add(even);
    return odd.add(even);
  }
}
