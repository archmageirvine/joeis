package irvine.oeis.a241;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a046.A046034;

/**
 * A241681 Numbers n such that the decimal digits of n are also the prime divisors of n.
 * @author Gregory Morse
 */
public class A241681 extends FilterSequence {

  /** Construct the sequence. */
  public A241681() {
    super(1, new A046034(), n -> {
      final String digits = n.toString();
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (p.compareTo(Z.TEN) >= 0 || !digits.contains(p.toString())) {
          return false;
        }
      }
      for (int k = 0; k < digits.length(); ++k) {
        if (fs.getExponent(Z.valueOf(digits.charAt(k) - '0')) == 0) {
          return false;
        }
      }
      return true;
    });
  }
}
