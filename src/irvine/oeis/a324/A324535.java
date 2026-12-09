package irvine.oeis.a324;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A324535 An analog of sigma(n)-n (A001065) for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * (A083221).
 * @author Gregory Morse
 */
public class A324535 extends LambdaSequence {

  /** Construct the sequence. */
  public A324535() {
    this(new EratosthenesFactorization());
  }

  private A324535(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      return fs.sigma().subtract(fs.product());
    });
  }
}
