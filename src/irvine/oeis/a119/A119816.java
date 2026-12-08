package irvine.oeis.a119;

import irvine.oeis.LambdaSequence;

/**
 * A119816 Least positive integers that can appear as the coefficient of x^n the n-th iteration of an integer function F(x) where F(0)=0, for n&gt;=1; the F(x) that satisfies this minimal condition is the g.f. of A119815.
 * function F(x) where F(0)=0, for n&gt;=1; the F(x) that satisfies this minimal condition is the g.f. of A119815.
 * @author Gregory Morse
 */
public class A119816 extends LambdaSequence {

  /** Construct the sequence. */
  public A119816() {
    super(1, new A119815().iterateDiagonal(0));
  }
}
