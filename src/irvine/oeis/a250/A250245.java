package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A250245 Permutation of natural numbers: a(1) = 1, a(n) = A083221(A055396(n),a(A246277(n))).
 * @author Gregory Morse
 */
public class A250245 extends LambdaSequence {

  /** Construct the sequence. */
  public A250245() {
    this(new EratosthenesFactorization());
  }

  private A250245(final EratosthenesFactorization model) {
    super(1, n -> model.inverse(Z.valueOf(n)));
  }
}
