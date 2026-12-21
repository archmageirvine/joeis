package irvine.oeis.a325;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325248 Heinz number of the omega-sequence of n.
 * @author Gregory Morse
 */
public class A325248 extends LambdaSequence {

  /** Construct the sequence. */
  public A325248() {
    super(1, n -> PartitionFrequencies.heinz(PartitionFrequencies.omega(n)));
  }
}
