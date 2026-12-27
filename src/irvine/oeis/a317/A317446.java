package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317446 Number of permutations of [n] whose lengths of increasing runs are distinct triangular numbers.
 * @author Gregory Morse
 */
public class A317446 extends A317166 {

  /** Construct the sequence. */
  public A317446() {
    super(Predicates.TRIANGULAR::is);
  }
}
