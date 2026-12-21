package irvine.oeis.a325;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325275 Heinz number of the omega-sequence of n!.
 * @author Gregory Morse
 */
public class A325275 extends LambdaSequence {

  /** Construct the sequence. */
  public A325275() {
    super(0, n -> PartitionFrequencies.heinz(PartitionFrequencies.factorial(n)));
  }
}
