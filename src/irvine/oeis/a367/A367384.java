package irvine.oeis.a367;

import irvine.oeis.DirectSequence;
import irvine.oeis.a078.A078531;
import irvine.oeis.triangle.IterationRootSequence;

/**
 * A367384 Expansion of g.f. A(x) satisfying A( sqrt(A(x)^2 - 8*A(x)^3) ) = x.
 * @author Gregory Morse
 */
public class A367384 extends IterationRootSequence {

  private A367384(final DirectSequence seq) {
    super((n, iterate) -> seq.a(n - 1).shiftLeft(n - 1).subtract(iterate.apply(2, n)).divide2());
  }

  /** Construct the sequence. */
  public A367384() {
    this(DirectSequence.create(0, new A078531()));
  }
}
