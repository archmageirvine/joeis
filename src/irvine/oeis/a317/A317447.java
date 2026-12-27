package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317447 Number of permutations of [n] whose lengths of increasing runs are distinct prime numbers.
 * @author Gregory Morse
 */
public class A317447 extends A317166 {

  /** Construct the sequence. */
  public A317447() {
    super(Predicates.PRIME::is);
  }
}
