package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A286310 G.f.: 1 + Sum_{n&gt;=1} a(n)*x^n/(1 - x^n) = 1/(1 - x/(1 - 2*x/(1 - 3*x/(1 - 4*x/(1 - ...))))).
 * @author Gregory Morse
 */
public class A286310 extends LambdaSequence {

  /** Construct the sequence. */
  public A286310() {
    super(1, A286310::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.MOBIUS.z(Z.valueOf(n)
      .divide(d).longValueExact())
      .multiply(Functions.MULTIFACTORIAL.z(2, Z.TWO.multiply(d)
      .subtract(Z.ONE).longValueExact())));
  }
}
