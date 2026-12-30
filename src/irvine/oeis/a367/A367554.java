package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a047.A047996;

/**
 * A367554 a(n) is the number of 2n-regular circulant graphs of order 53.
 * @author Gregory Morse
 */
public class A367554 extends Sequence0 {

  // The units modulo 53 modulo sign act cyclically on the 26 step pairs.
  private final Sequence mRow = new A047996().skip(26 * 27 / 2);
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN <= 26 ? mRow.next() : null;
  }
}
