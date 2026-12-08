package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a064.A064989;

/**
 * A250470 a(n) = A249817(A064989(A249818(n))).
 * @author Gregory Morse
 */
public class A250470 extends LambdaSequence {

  /** Construct the sequence. */
  public A250470() {
    this(new EratosthenesFactorization(), new A064989());
  }

  private A250470(final EratosthenesFactorization model, final A064989 previous) {
    super(1, n -> model.exchange(previous.a(model.exchange(Z.valueOf(n), true)), false));
  }
}
