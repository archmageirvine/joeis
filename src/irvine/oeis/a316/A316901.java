package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316901 Heinz numbers of integer partitions into relatively prime parts whose reciprocal sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A316901 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316901() {
    super(false, p -> A316888.coprime(p) && A316855.reciprocalSum(p).num().equals(Z.ONE));
  }
}
