package irvine.oeis.a363;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a155.A155585;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A363393 Triangle read by rows. T(n, k) = [x^k] (2 - Sum_{k=0..n} binomial(n, k)*Euler(k, 1)*(-2*x)^k).
 * @author Gregory Morse
 */
public class A363393 extends LambdaTriangle {

  private A363393(final DirectSequence tangent) {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(tangent.a(k)));
  }

  /** Construct the sequence. */
  public A363393() {
    this(DirectSequence.create(new A155585()));
  }
}
