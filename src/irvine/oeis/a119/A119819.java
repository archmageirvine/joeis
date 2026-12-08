package irvine.oeis.a119;

import irvine.oeis.triangle.IterationRootSequence;

/**
 * A119819 a(n) equals the coefficient of x^(n-1) in the (n-1)-th iteration of g.f. A(x) for n&gt;1, with a(1)=1.
 * @author Gregory Morse
 */
public class A119819 extends IterationRootSequence {

  /** Construct the sequence. */
  public A119819() {
    super((n, iterate) -> iterate.apply(n - 1, n - 1));
  }
}
