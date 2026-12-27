package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317445 Number of permutations of [n] whose lengths of increasing runs are distinct squares.
 * @author Gregory Morse
 */
public class A317445 extends A317166 {

  /** Construct the sequence. */
  public A317445() {
    super(Predicates.SQUARE::is);
  }
}
