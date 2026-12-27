package irvine.oeis.a274;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057977;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A274883 Triangle read by rows, T(n,k) = 2^k*binomial(n,k)*A057977(n-k) for n&gt;=0 and 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A274883 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A057977());

  /** Construct the sequence. */
  public A274883() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n - k)).shiftLeft(k));
  }
}
