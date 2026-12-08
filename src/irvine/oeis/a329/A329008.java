package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329008 a(n) = p(0,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(3) as in A327321.
 * A327321.
 * @author Gregory Morse
 */
public class A329008 extends LambdaSequence {

  /** Construct the sequence. */
  public A329008() {
    super(1, n -> A327320.value(n, 3, 1, 0));
  }
}
