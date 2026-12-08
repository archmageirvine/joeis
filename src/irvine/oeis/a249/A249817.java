package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A249817 Permutation of natural numbers: a(1) = 1, a(n) = A083221(A055396(n),A246277(n)).
 * @author Gregory Morse
 */
public class A249817 extends LambdaSequence {

  /** Construct the sequence. */
  public A249817() {
    this(new EratosthenesFactorization());
  }

  private A249817(final EratosthenesFactorization model) {
    super(1, n -> model.exchange(Z.valueOf(n), false));
  }
}
