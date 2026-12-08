package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119818 a(n) is the least nonnegative integer that can appear as the coefficient of x^n in the n-th iteration of any integer function that begins with the same initial n-1 terms as the g.f. of A119817 for n&gt;1, with a(1)=1.
 * any integer function that begins with the same initial n-1 terms as the g.f. of A119817 for n&gt;1, with a(1)=1.
 * @author Gregory Morse
 */
public class A119818 extends LambdaSequence {

  /** Construct the sequence. */
  public A119818() {
    super(1, new A119817().iterateDiagonal(0));
  }
}
