package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A349771 Integers k with an odd number of digits such that, if m is the number formed from k by deleting its middle digit, then k/m is an integer.
 * @author Gregory Morse
 */
public class A349771 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A349771() {
    super(1, 1, n -> {
      final String s = Long.toString(n);
      final int mid = s.length() / 2;
      if (mid == 0 || (s.length() & 1) == 0) {
        return false;
      }
      final Z v = DigitEdits.number(s.substring(0, mid) + s.substring(mid + 1));
      return Z.valueOf(n).mod(v).isZero();
    });
  }
}
