package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329011 a(n) = p(0,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(5) as in A327322.
 * A327322.
 * @author Gregory Morse
 */
public class A329011 extends LambdaSequence {

  /** Construct the sequence. */
  public A329011() {
    super(1, n -> A327320.value(n, 5, 1, 0));
  }
}
