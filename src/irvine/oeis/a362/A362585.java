package irvine.oeis.a362;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000670;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362585 Triangle read by rows, T(n, k) = A000670(n) * binomial(n, k).
 * @author Gregory Morse
 */
public class A362585 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A000670());

  /** Construct the sequence. */
  public A362585() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n)));
  }
}
