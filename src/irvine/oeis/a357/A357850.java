package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357850 Numbers whose prime indices do not have weakly decreasing run-sums. Heinz numbers of the partitions counted by A357865.
 * @author Gregory Morse
 */
public class A357850 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357850() {
    super(false, p -> !ordered(runSums(p), false, false));
  }
}
