package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166882 a(n) = coefficient of x^n in the n-th iteration of (x + x^2 + x^3) for n&gt;=1.
 * @author Gregory Morse
 */
public class A166882 extends LambdaSequence {

  /** Construct the sequence. */
  public A166882() {
    super(1, new A166884().iterateDiagonal(0));
  }
}
