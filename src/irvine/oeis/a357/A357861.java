package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357861 Numbers whose prime indices have weakly decreasing run-sums. Heinz numbers of the partitions counted by A304406.
 * @author Gregory Morse
 */
public class A357861 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357861() {
    super(true, p -> ordered(runSums(p), false, false));
  }
}
