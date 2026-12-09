package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A166751 Even positive integers in which, when written in binary, each run of 0's is of exactly the same length as the run of 1's immediately before it.
 * @author Gregory Morse
 */
public class A166751 extends Sequence1 {

  /** Construct the sequence. */
  public A166751() {
    super();
  }

  private Z mN = Z.ZERO;

  private static Z append(final Z prefix, final int length) {
    return prefix.shiftLeft(2 * length).add(Z.ONE.shiftLeft(length).subtract(1).shiftLeft(length));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z value = Z.ZERO;
    int length = 1;
    // The leading bit fixes the bit-length layer. The other bits
    // give the lexicographic composition rank: 0 cuts, 1 continues.
    for (int k = mN.bitLength() - 2; k >= 0; --k) {
      if (mN.testBit(k)) {
        ++length;
      } else {
        value = append(value, length);
        length = 1;
      }
    }
    return append(value, length);
  }
}
