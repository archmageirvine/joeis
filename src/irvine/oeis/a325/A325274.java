package irvine.oeis.a325;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325274 Sum of the omega-sequence of n!.
 * @author Gregory Morse
 */
public class A325274 extends LambdaSequence {

  /** Construct the sequence. */
  public A325274() {
    super(0, n -> Z.valueOf(Arrays.stream(PartitionFrequencies.factorial(n)).asLongStream().sum()));
  }
}
