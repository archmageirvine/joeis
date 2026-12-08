package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A302041 An omega analog for a nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302041 extends LambdaSequence {

  /** Construct the sequence. */
  public A302041() {
    this(new EratosthenesFactorization());
  }

  private A302041(final EratosthenesFactorization model) {
    super(1, n -> Z.valueOf(model.factors(Z.valueOf(n)).omega()));
  }
}
