package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.base.ScaledKeithSequence;

/**
 * A130010 Keith numbers together with the numbers from 0 through 9.
 * @author Gregory Morse
 */
public class A130010 extends ScaledKeithSequence {

  private int mDigit = 0;

  /** Construct the sequence. */
  public A130010() {
    super(10, 1, 1);
  }

  @Override
  public Z next() {
    return mDigit < 10 ? Z.valueOf(mDigit++) : super.next();
  }
}
