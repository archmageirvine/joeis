package irvine.oeis.a166;

import irvine.oeis.LambdaSequence;

/**
 * A166889 Coefficients of x^n in the (n+1)-th iteration of x*(1+x)^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A166889 extends LambdaSequence {

  /** Construct the sequence. */
  public A166889() {
    super(1, new A166890().iterateDiagonal(1));
  }
}
