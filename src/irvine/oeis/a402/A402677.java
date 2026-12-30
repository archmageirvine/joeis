package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A402677 Numbers whose powerful part (A057521) is an Achilles number (A052486).
 * @author Gregory Morse
 */
public class A402677 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402677() {
    super(1, k -> {
      final FactorSequence fs = Jaguar.factor(k);
      int gcd = 0;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        if (e > 1) {
          gcd = Functions.GCD.i(gcd, e);
        }
      }
      return gcd == 1;
    });
  }
}
