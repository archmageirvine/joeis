package irvine.oeis.a385;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A385932 Composite numbers m such that the sum of digits of m divides the sum of digits of prime factors of m (counted with multiplicity).
 * @author Gregory Morse
 */
public class A385932 extends FilterSequence {

  /** Construct the sequence. */
  public A385932() {
    super(1, new A002808(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      long sum = 0;
      for (final Z p : fs.toZArray()) {
        sum += Functions.DIGIT_SUM.l(p) * fs.getExponent(p);
      }
      return sum % Functions.DIGIT_SUM.l(n) == 0;
    });
  }
}
