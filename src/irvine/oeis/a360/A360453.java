package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360453 Numbers for which the prime multiplicities (or sorted signature) have the same median as the distinct prime indices.
 * @author Gregory Morse
 */
public class A360453 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360453() {
    super(true, p -> median2(Arrays.stream(runs(p)).sorted().toArray()) == median2(Arrays.stream(p).distinct().toArray()));
  }
}
