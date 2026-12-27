package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100787 First differences give the same sequence written as a string of individual digits.
 * @author Gregory Morse
 */
public class A100787 extends Sequence1 {

  private final StringBuilder mDigits = new StringBuilder();
  private Z mA;
  private int mIndex = 0;

  protected A100787(final int seed) {
    mA = Z.valueOf(seed);
  }

  /** Construct the sequence. */
  public A100787() {
    this(1);
  }

  @Override
  public Z next() {
    if (mDigits.length() != 0) {
      mA = mA.add(mDigits.charAt(mIndex++) - '0');
    }
    mDigits.append(mA);
    return mA;
  }
}
