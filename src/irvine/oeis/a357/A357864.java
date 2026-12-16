package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357864 Numbers whose prime indices have strictly decreasing run-sums. Heinz numbers of the partitions counted by A304430.
 * @author Gregory Morse
 */
public class A357864 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357864() {
    super(true, p -> ordered(runSums(p), false, true));
  }
}
