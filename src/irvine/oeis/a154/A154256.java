package irvine.oeis.a154;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a166.A166890;

/**
 * A154256 Coefficients of x^n in the (n-1)-th iterations of x*(1+x)^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A154256 extends LambdaSequence {

  /** Construct the sequence. */
  public A154256() {
    super(1, new A166890().iterateDiagonal(-1));
  }
}
