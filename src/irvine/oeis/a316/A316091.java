package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316091 Heinz numbers of integer partitions of prime numbers.
 * @author Gregory Morse
 */
public class A316091 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316091() {
    super(false, p -> Z.valueOf(sum(p)).isProbablePrime());
  }
}
