package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325272 Adjusted frequency depth of n!.
 * @author Gregory Morse
 */
public class A325272 extends LambdaSequence {

  /** Construct the sequence. */
  public A325272() {
    super(1, n -> Z.valueOf(PartitionFrequencies.factorial(n).length));
  }
}
