package irvine.oeis.a111;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000085;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A111062 Triangle T(n, k) = binomial(n, k) * A000085(n-k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A111062 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A000085());

  /** Construct the sequence. */
  public A111062() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n - k)));
  }
}
