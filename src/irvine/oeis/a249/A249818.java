package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A249818 Permutation of natural numbers: a(1) = 1, a(n) = A246278(A055396(n),A078898(n)).
 * @author Gregory Morse
 */
public class A249818 extends LambdaSequence {

  /** Construct the sequence. */
  public A249818() {
    this(new EratosthenesFactorization());
  }

  private A249818(final EratosthenesFactorization model) {
    super(1, n -> model.exchange(Z.valueOf(n), true));
  }
}
