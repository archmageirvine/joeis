package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A249826 Permutation of natural numbers: a(n) = A078898(A003961(A003961(A003961(2*n)))).
 * @author Gregory Morse
 */
public class A249826 extends LambdaSequence {

  /** Construct the sequence. */
  public A249826() {
    this(new EratosthenesFactorization());
  }

  private A249826(final EratosthenesFactorization model) {
    super(1, n -> model.sieveColumn(4, model.entry(4, Z.valueOf(n), true)));
  }
}
