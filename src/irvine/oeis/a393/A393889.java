package irvine.oeis.a393;

import irvine.oeis.gf.WeightedCompositionSequence;

/**
 * A393889 G.f. A(x) satisfies 4*A(x) = 1 + x + 3*A(x*A(x)).
 * @author Gregory Morse
 */
public class A393889 extends WeightedCompositionSequence {

  /** Construct the sequence. */
  public A393889() {
    super(3);
  }
}
