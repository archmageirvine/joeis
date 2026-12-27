package irvine.oeis.a377;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000522;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A377661 Triangle read by rows: T(n, k) = e*Gamma(n - k + 1, 1)*binomial(n, k)^2.
 * @author Gregory Morse
 */
public class A377661 extends LambdaTriangle {

  private A377661(final DirectSequence permutations) {
    super(0, (n, k) -> Binomial.binomial(n, k).square().multiply(permutations.a(n - k)));
  }

  /** Construct the sequence. */
  public A377661() {
    this(DirectSequence.forceCreate(0, new A000522()));
  }
}
