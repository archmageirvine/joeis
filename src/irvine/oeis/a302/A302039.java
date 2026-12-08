package irvine.oeis.a302;

import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A302039 Analog of A056239 for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302039 extends LambdaSequence {

  /** Construct the sequence. */
  public A302039() {
    this(new EratosthenesFactorization());
  }

  private A302039(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      Z total = Z.ZERO;
      for (final Z p : fs.toZArray()) {
        total = total.add(Functions.PRIME_PI.z(p).multiply(fs.getExponent(p)));
      }
      return total;
    });
  }
}
