package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A345664 Primes whose digit reversal is the product of two (not necessarily distinct) emirps.
 * @author Gregory Morse
 */
public class A345664 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A345664() {
    super(1, p -> {
      final FactorSequence fs = Jaguar.factor(Functions.REVERSE.z(p));
      if (fs.bigOmega() != 2) {
        return false;
      }
      for (final Z q : fs.toZArray()) {
        if (!Predicates.EMIRP.is(10, q)) {
          return false;
        }
      }
      return true;
    });
  }
}
