package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329007 a(n) = p(2,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(2) as in A327320.
 * A327320.
 * @author Gregory Morse
 */
public class A329007 extends LambdaSequence {

  /** Construct the sequence. */
  public A329007() {
    super(1, n -> A327320.value(n, 2, 1, 2));
  }
}
