package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A302050 An analog of M\u00f6bius function (A008683) for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * (A083221).
 * @author Gregory Morse
 */
public class A302050 extends LambdaSequence {

  /** Construct the sequence. */
  public A302050() {
    this(new EratosthenesFactorization());
  }

  private A302050(final EratosthenesFactorization model) {
    super(1, n -> Z.valueOf(model.factors(Z.valueOf(n)).mobius()));
  }
}
