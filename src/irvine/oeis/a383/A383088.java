package irvine.oeis.a383;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A383088 Numbers whose multiset of prime indices does not have all equal run-sums.
 * @author Gregory Morse
 */
public class A383088 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A383088() {
    super(false, p -> Arrays.stream(runSums(p)).distinct().count() != 1);
  }
}
