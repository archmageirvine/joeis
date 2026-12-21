package irvine.oeis.a373;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A373948 Run-compression encoded as a transformation of compositions in standard order.
 * @author Gregory Morse
 */
public class A373948 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A373948() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLeaders(p, CompositionParts.RunType.EQUAL)));
  }
}
