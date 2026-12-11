package irvine.oeis.a393;

import irvine.oeis.gf.WeightedCompositionSequence;

/**
 * A393888 G.f. A(x) satisfies 3*A(x) = 1 + x + 2*A(x*A(x)).
 * @author Gregory Morse
 */
public class A393888 extends WeightedCompositionSequence {

  /** Construct the sequence. */
  public A393888() {
    super(2);
  }
}
