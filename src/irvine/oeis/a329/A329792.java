package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A329792 Smallest positive k such that k*n contains only the digits 1,2,3,4,5, or -1 if no such k exists.
 * @author Gregory Morse
 */
public class A329792 extends DigitConstrainedMultiple {

  private int mN = -1;

  /** Construct the sequence. */
  public A329792() {
    super(0, Mode.ANY, 0b111110, false);
  }

  @Override
  public Z next() {
    final Z m = super.next();
    ++mN;
    return m.signum() < 0 ? m : m.divide(mN);
  }
}
