package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329018 a(n) = p(1,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(3/2) as in A328644.
 * A328644.
 * @author Gregory Morse
 */
public class A329018 extends LambdaSequence {

  /** Construct the sequence. */
  public A329018() {
    super(1, n -> A327320.value(n, 3, 2, 1));
  }
}
