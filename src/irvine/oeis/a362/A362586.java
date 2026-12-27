package irvine.oeis.a362;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a094.A094088;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362586 Triangle read by rows, T(n, k) = A094088(n) * binomial(n, k).
 * @author Gregory Morse
 */
public class A362586 extends LambdaTriangle {

  private static final DirectSequence SEQ = DirectSequence.create(0, new A094088());

  /** Construct the sequence. */
  public A362586() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(SEQ.a(n)));
  }
}
