package irvine.oeis.a109;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A109449 Triangle read by rows, T(n,k) = binomial(n,k)*A000111(n-k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A109449 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A000111());

  /** Construct the sequence. */
  public A109449() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n - k)));
  }
}
