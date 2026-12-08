package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a327.A327320;

/**
 * A329016 a(n) = p(2,n), where p(x,n) is the strong divisibility sequence of polynomials based on sqrt(6) as in A327323.
 * A327323.
 * @author Gregory Morse
 */
public class A329016 extends LambdaSequence {

  /** Construct the sequence. */
  public A329016() {
    super(1, n -> A327320.value(n, 6, 1, 2));
  }
}
