package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A122569 Consider the Thue-Morse sequence (A010059) at each iteration. Read each reversed string as a binary number and convert it to a decimal number.
 * @author Gregory Morse
 */
public class A122569 extends Sequence1 {

  private Z mValue;
  private int mWidth = 1;

  /**
   * Construct the sequence.
   * @param start initial bit
   */
  protected A122569(final int start) {
    mValue = Z.valueOf(start);
  }

  /** Construct the sequence. */
  public A122569() {
    this(1);
  }

  @Override
  public Z next() {
    final Z res = mValue;
    mValue = Z.ONE.shiftLeft(mWidth).subtract(1).subtract(res).shiftLeft(mWidth).add(res);
    mWidth = Math.multiplyExact(mWidth, 2);
    return res;
  }
}
