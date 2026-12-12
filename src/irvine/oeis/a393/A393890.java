package irvine.oeis.a393;

import irvine.oeis.gf.WeightedCompositionSequence;

/**
 * A393890 G.f. A(x) satisfies 5*A(x) = 1 + x + 4*A(x*A(x)).
 * @author Gregory Morse
 */
public class A393890 extends WeightedCompositionSequence {

  /** Construct the sequence. */
  public A393890() {
    super(4);
  }
}
