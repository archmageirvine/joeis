package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329005 a(n) = p(0,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(2) as in A327320.
 * A327320.
 * @author Gregory Morse
 */
public class A329005 extends LambdaSequence {

  /** Construct the sequence. */
  public A329005() {
    super(1, n -> A327320.value(n, 2, 1, 0));
  }
}
