package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a166.A166890;

/**
 * A119820 Coefficients of x^n in the n-th iteration of x*(1+x)^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A119820 extends LambdaSequence {

  /** Construct the sequence. */
  public A119820() {
    super(1, new A166890().iterateDiagonal(0));
  }
}
