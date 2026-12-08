package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329006 a(n) = p(1,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(2) as in A327320.
 * A327320.
 * @author Gregory Morse
 */
public class A329006 extends LambdaSequence {

  /** Construct the sequence. */
  public A329006() {
    super(1, n -> A327320.value(n, 2, 1, 1));
  }
}
