package irvine.oeis.a357;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357707 Numbers whose prime indices have equal number of parts congruent to each of 1 and 3 (mod 4).
 * @author Gregory Morse
 */
public class A357707 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357707() {
    super(true, p -> Arrays.stream(p).filter(v -> v % 4 == 1).count() == Arrays.stream(p).filter(v -> v % 4 == 3).count());
  }
}
