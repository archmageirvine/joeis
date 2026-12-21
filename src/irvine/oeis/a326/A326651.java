package irvine.oeis.a326;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A326651 a(n) = Sum_{k&gt;0} k * A326616(k,n).
 * @author Gregory Morse
 */
public class A326651 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A326651() {
    super(0, new LambdaSequence(0, n -> A326650.column(n, true)), 0);
  }
}
