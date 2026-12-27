package irvine.oeis.a317;

import irvine.math.predicate.Predicates;

/**
 * A317444 Number of permutations of [n] whose lengths of increasing runs are distinct Fibonacci numbers.
 * @author Gregory Morse
 */
public class A317444 extends A317166 {

  /** Construct the sequence. */
  public A317444() {
    super(Predicates.FIBONACCI::is);
  }
}
