package irvine.oeis.a156;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000166;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156788 Triangle T(n, k) = binomial(n, k)*A000166(n-k)*k^n with T(0, 0) = 1, read by rows.
 * @author Gregory Morse
 */
public class A156788 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A000166());

  /** Construct the sequence. */
  public A156788() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n - k)).multiply(Z.valueOf(k).pow(n)));
  }
}
