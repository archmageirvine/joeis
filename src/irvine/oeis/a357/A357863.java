package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357863 Numbers whose prime indices do not have strictly increasing run-sums. Heinz numbers of the partitions not counted by A304428.
 * @author Gregory Morse
 */
public class A357863 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357863() {
    super(false, p -> !ordered(runSums(p), true, true));
  }
}
