package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.DigitEdits;

/**
 * A225985 List the positive numbers, remove even digits (including zeros) from each term; sequence = remaining terms.
 * @author Gregory Morse
 */
public class A225985 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final String t = Long.toString(++mN).replaceAll("[02468]", "");
      if (!t.isEmpty()) {
        return DigitEdits.number(t);
      }
    }
  }
}
