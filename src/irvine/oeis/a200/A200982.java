package irvine.oeis.a200;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A200982 Numbers k such that 1^(lambda(k)/2) + 2^(lambda(k)/2) + ... + (k - 1)^(lambda(k)/2) = 0 (mod k), where lambda is the Carmichael reduced totient function.
 * @author Gregory Morse
 */
public class A200982 extends FilterSequence {

  /** Construct the sequence. */
  public A200982() {
    super(new A000027(), A200982::is);
  }

  private static boolean is(final Z n) {
    if (n.isOne()) {
      return true;
    }
    if (n.equals(Z.TWO)) {
      return false;
    }
    final Z power = Functions.CARMICHAEL_LAMBDA.z(n).divide2();
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      // The sum of powers modulo an odd prime power p^e is either
      // zero or -p^(e-1), according as p-1 does not divide or divides power.
      // For powers of 2 use the pairing x and -x when power is odd.
      if (p.equals(Z.TWO)) {
        if (fs.getExponent(p) == 1 || power.isEven() || power.isOne()) {
          return false;
        }
      } else if (power.mod(p.subtract(1)).isZero()) {
        return false;
      }
    }
    return true;
  }
}
