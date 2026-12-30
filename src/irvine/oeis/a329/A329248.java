package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A329248 Lexicographically earliest sequence S of distinct terms such that a(n) is divisible by the last odd digit of S, with a(1) = 1.
 * @author Gregory Morse
 */
public class A329248 extends LeastUnusedMultipleSequence {

  private Z mOdd = Z.ONE;

  /** Construct the sequence. */
  public A329248() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    Z t = j;
    while (!t.isZero()) {
      if (t.isOdd()) {
        mOdd = Z.valueOf(t.mod(10));
        break;
      }
      t = t.divide(10);
    }
    return multiple(mOdd);
  }
}
