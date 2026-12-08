package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A302051 An analog of A000005 for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302051 extends LambdaSequence {

  /** Construct the sequence. */
  public A302051() {
    this(new EratosthenesFactorization());
  }

  private A302051(final EratosthenesFactorization model) {
    super(1, n -> model.factors(Z.valueOf(n)).sigma0());
  }
}
