package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317130 Number of permutations of [n] whose lengths of increasing runs are triangular numbers.
 * @author Gregory Morse
 */
public class A317130 extends A317128 {

  /** Construct the sequence. */
  public A317130() {
    super(Predicates.TRIANGULAR::is);
  }
}
