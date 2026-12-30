package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A048817 Numerators of convergents to A058914.
 * @author Gregory Morse
 */
public class A048817 extends Sequence0 {

  private final A048820 mDigits = new A048820();
  private Z mLeft;
  private Z mRight = Z.ONE;

  protected A048817(final boolean numerator) {
    mLeft = numerator ? Z.ZERO : Z.ONE;
  }

  /** Construct the sequence. */
  public A048817() {
    this(true);
  }

  @Override
  public Z next() {
    // Include intermediate convergents. The Minkowski question mark
    // fixes this constant, so its bits give the Stern-Brocot path.
    final Z t = mLeft.add(mRight);
    if (mDigits.next().isZero()) {
      mRight = t;
    } else {
      mLeft = t;
    }
    return t;
  }
}
