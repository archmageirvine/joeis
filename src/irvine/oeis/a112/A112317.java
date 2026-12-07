package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a166.A166900;

/**
 * A112317 Coefficients of x^n in the n-th iteration of (x + x^2) for n&gt;=1.
 * @author Gregory Morse
 */
public class A112317 extends LambdaSequence {

  /** Construct the sequence. */
  public A112317() {
    super(1, new A166900().iterateDiagonal(0));
  }
}
