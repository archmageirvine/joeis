package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316520 Heinz numbers of integer partitions whose average is a prime number.
 * @author Gregory Morse
 */
public class A316520 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316520() {
    super(false, p -> sum(p) % p.length == 0 && Z.valueOf(sum(p) / p.length).isPrime());
  }
}
