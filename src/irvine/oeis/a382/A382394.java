package irvine.oeis.a382;

import irvine.oeis.a128.A128899;
import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A382394 a(n) = Sum_{k=0..n} A128899(n,k)^3.
 * @author Gregory Morse
 */
public class A382394 extends RowSumSequence {

  /** Construct the sequence. */
  public A382394() {
    super(0, new SingleTransformSequence(0, (a, n) -> a.pow(3), new A128899()));
  }
}
