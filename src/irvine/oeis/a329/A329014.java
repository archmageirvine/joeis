package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329014 a(n) = p(0,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(6) as in A327323.
 * A327323.
 * @author Gregory Morse
 */
public class A329014 extends LambdaSequence {

  /** Construct the sequence. */
  public A329014() {
    super(1, n -> A327320.value(n, 6, 1, 0));
  }
}
