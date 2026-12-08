package irvine.oeis.a119;

import irvine.oeis.triangle.IterationRootSequence;

/**
 * A119815 Integer a(n) produces the least positive integer coefficient of x^n in the n-th iteration of g.f. A(x) where A(0)=0.
 * where A(0)=0.
 * @author Gregory Morse
 */
public class A119815 extends IterationRootSequence {

  /** Construct the sequence. */
  public A119815() {
    super(minimumDiagonal(true));
  }
}
