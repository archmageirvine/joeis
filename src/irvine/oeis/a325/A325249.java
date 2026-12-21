package irvine.oeis.a325;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325249 Sum of the omega-sequence of n.
 * @author Gregory Morse
 */
public class A325249 extends LambdaSequence {

  /** Construct the sequence. */
  public A325249() {
    super(1, n -> Z.valueOf(Arrays.stream(PartitionFrequencies.omega(n)).asLongStream().sum()));
  }
}
