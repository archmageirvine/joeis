package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A250246 Permutation of natural numbers: a(1) = 1, a(n) = A246278(A055396(n), a(A078898(n))).
 * @author Gregory Morse
 */
public class A250246 extends LambdaSequence {

  /** Construct the sequence. */
  public A250246() {
    this(new EratosthenesFactorization());
  }

  private A250246(final EratosthenesFactorization model) {
    super(1, n -> model.factors(Z.valueOf(n)).product());
  }
}
