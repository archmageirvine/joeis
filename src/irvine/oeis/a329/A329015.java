package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329015 a(n) = p(1,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(6) as in A327323.
 * A327323.
 * @author Gregory Morse
 */
public class A329015 extends LambdaSequence {

  /** Construct the sequence. */
  public A329015() {
    super(1, n -> A327320.value(n, 6, 1, 1));
  }
}
