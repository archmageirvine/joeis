package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104696 Rearrangement of positive integers: change odd digits d to 10-d.
 * @author Gregory Morse
 */
public class A104696 extends LambdaSequence {

  /** Construct the sequence. */
  public A104696() {
    super(1, n -> {
      final StringBuilder s = new StringBuilder(Long.toString(n));
      for (int k = 0; k < s.length(); ++k) {
        final int d = s.charAt(k) - '0';
        if ((d & 1) != 0) {
          s.setCharAt(k, (char) ('0' + 10 - d));
        }
      }
      return new Z(s);
    });
  }
}
