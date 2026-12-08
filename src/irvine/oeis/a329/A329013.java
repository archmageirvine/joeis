package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329013 a(n) = p(2,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(5) as in A327322.
 * A327322.
 * @author Gregory Morse
 */
public class A329013 extends LambdaSequence {

  /** Construct the sequence. */
  public A329013() {
    super(1, n -> A327320.value(n, 5, 1, 2));
  }
}
