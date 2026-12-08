package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A249815 Permutation of natural numbers: a(n) = A249741(A055396(n+1), A246277(n+1)).
 * @author Gregory Morse
 */
public class A249815 extends LambdaSequence {

  /** Construct the sequence. */
  public A249815() {
    this(new EratosthenesFactorization());
  }

  private A249815(final EratosthenesFactorization model) {
    super(1, n -> model.exchange(Z.valueOf(n).add(1), false).subtract(1));
  }
}
