package irvine.oeis.a371;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.LambdaSequence;

/**
 * A371795 Number of non-biquanimous integer partitions of n.
 * @author Gregory Morse
 */
public class A371795 extends LambdaSequence {

  /** Construct the sequence. */
  public A371795() {
    super(0, n -> n == 0 ? Z.ZERO : IntegerPartition.count(Math.toIntExact(n), p -> !EqualBlockSums.split(p, 2)));
  }
}
