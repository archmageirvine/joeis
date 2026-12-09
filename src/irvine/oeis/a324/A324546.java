package irvine.oeis.a324;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A324546 An analog of deficiency (A033879) for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * (A083221).
 * @author Gregory Morse
 */
public class A324546 extends LambdaSequence {

  /** Construct the sequence. */
  public A324546() {
    this(new EratosthenesFactorization());
  }

  private A324546(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      return fs.product().multiply2().subtract(fs.sigma());
    });
  }
}
