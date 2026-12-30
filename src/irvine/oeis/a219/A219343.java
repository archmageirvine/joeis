package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A219343 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} A(n*x)^n * (n^3*x)^n/n! * exp(-n^3*x*A(n*x)).
 * @author Gregory Morse
 */
public class A219343 extends ImplicitWeightedExponentialSum {

  /** Construct the sequence. */
  public A219343() {
    super(1);
  }

  @Override
  protected Z weight(final int n, final int k) {
    return Functions.STIRLING2.z(n + 2 * k, k);
  }
}
