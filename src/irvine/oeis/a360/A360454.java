package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360454 Numbers for which the prime multiplicities (or sorted signature) have the same median as the prime indices.
 * @author Gregory Morse
 */
public class A360454 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360454() {
    super(true, p -> median2(Arrays.stream(runs(p)).sorted().toArray()) == median2(p));
  }
}
