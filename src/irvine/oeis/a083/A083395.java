package irvine.oeis.a083;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A083395 Multiply the digits in pairs, stop when reach a number with an odd number of digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A083395 extends FiniteSequence {

  /** Construct the sequence. */
  public A083395() {
    super(1, FINITE, new Z[0]);
    String s = "986888";
    while (true) {
      add(new Z(s));
      if ((s.length() & 1) != 0) {
        break;
      }
      final StringBuilder next = new StringBuilder();
      for (int k = 0; k < s.length(); k += 2) {
        next.append((s.charAt(k) - '0') * (s.charAt(k + 1) - '0'));
      }
      s = next.toString();
    }
  }
}
