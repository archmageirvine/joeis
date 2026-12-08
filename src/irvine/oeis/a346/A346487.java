package irvine.oeis.a346;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A346487 a(n) = A003557(A250246(n)).
 * @author Gregory Morse
 */
public class A346487 extends LambdaSequence {

  /** Construct the sequence. */
  public A346487() {
    this(new EratosthenesFactorization());
  }

  private A346487(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      Z quotient = Z.ONE;
      for (final Z p : fs.toZArray()) {
        quotient = quotient.multiply(p.pow(fs.getExponent(p) - 1));
      }
      return quotient;
    });
  }
}
