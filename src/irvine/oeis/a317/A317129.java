package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317129 Number of permutations of [n] whose lengths of increasing runs are squares.
 * @author Gregory Morse
 */
public class A317129 extends A317128 {

  /** Construct the sequence. */
  public A317129() {
    super(Predicates.SQUARE::is);
  }
}
