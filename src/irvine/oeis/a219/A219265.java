package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A219265 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} A(n^2*x)^n * (n^2*x)^n/n! * exp(-n^2*x*A(n^2*x)).
 * @author Gregory Morse
 */
public class A219265 extends ImplicitWeightedExponentialSum {

  /** Construct the sequence. */
  public A219265() {
    super(1);
  }

  @Override
  protected Z weight(final int n, final int k) {
    return Functions.STIRLING2.z(2 * n, k);
  }
}
