package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317131 Number of permutations of [n] whose lengths of increasing runs are prime numbers.
 * @author Gregory Morse
 */
public class A317131 extends A317128 {

  /** Construct the sequence. */
  public A317131() {
    super(Predicates.PRIME::is);
  }
}
