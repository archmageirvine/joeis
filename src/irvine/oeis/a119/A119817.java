package irvine.oeis.a119;

import irvine.oeis.triangle.IterationRootSequence;

/**
 * A119817 Integer a(n) produces the least nonnegative integer coefficient of x^n in the n-th iteration of g.f. A(x).
 * A(x).
 * @author Gregory Morse
 */
public class A119817 extends IterationRootSequence {

  /** Construct the sequence. */
  public A119817() {
    super(minimumDiagonal(false));
  }
}
