package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A360979 Primes that share no digits with their digit sum.
 * @author Gregory Morse
 */
public class A360979 extends FilterSequence {

  /** Construct the sequence. */
  public A360979() {
    super(1, new A000040(), n -> {
      final String digits = n.toString();
      for (final char c : Functions.DIGIT_SUM.z(n).toString().toCharArray()) {
        if (digits.indexOf(c) >= 0) {
          return false;
        }
      }
      return true;
    });
  }
}
