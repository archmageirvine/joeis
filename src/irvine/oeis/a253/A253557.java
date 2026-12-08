package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A253557 a(1) = 0; after which, a(2n) = 1 + a(n), a(2n+1) = a(A268674(2n+1)).
 * @author Gregory Morse
 */
public class A253557 extends LambdaSequence {

  /** Construct the sequence. */
  public A253557() {
    this(new EratosthenesFactorization());
  }

  private A253557(final EratosthenesFactorization model) {
    super(1, n -> Z.valueOf(model.factors(Z.valueOf(n)).bigOmega()));
  }
}
