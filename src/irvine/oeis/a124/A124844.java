package irvine.oeis.a124;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a061.A061084;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A124844 Triangle T(n,k)=binomial(n,k)*A061084(k), 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A124844 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A061084());

  /** Construct the sequence. */
  public A124844() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(k)));
  }
}
