package irvine.oeis.a362;

import irvine.math.z.Binomial;
import irvine.oeis.a243.A243664;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362849 Triangle read by rows, T(n, k) = A243664(n) * binomial(n, k).
 * @author Gregory Morse
 */
public class A362849 extends LambdaTriangle {

  private static final A243664 SEQ = new A243664();

  /** Construct the sequence. */
  public A362849() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n)));
  }
}
