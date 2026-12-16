package irvine.oeis.a356;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A356232 Numbers whose prime indices are all odd and cover an initial interval of odd positive integers.
 * @author Gregory Morse
 */
public class A356232 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A356232() {
    super(true, p -> even(p) == 0 && runs(p).length == p[0] / 2 + 1);
  }
}
