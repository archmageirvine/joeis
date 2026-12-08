package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166881 a(n) = coefficient of x^n in the (n-1)-th iteration of (x + x^2 + x^3) for n&gt;=1.
 * @author Gregory Morse
 */
public class A166881 extends LambdaSequence {

  /** Construct the sequence. */
  public A166881() {
    super(1, new A166884().iterateDiagonal(-1));
  }
}
