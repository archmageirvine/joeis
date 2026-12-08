package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A324545 An analog of sigma (A000203) for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A324545 extends LambdaSequence {

  /** Construct the sequence. */
  public A324545() {
    this(new EratosthenesFactorization());
  }

  private A324545(final EratosthenesFactorization model) {
    super(1, n -> model.factors(Z.valueOf(n)).sigma());
  }
}
