package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;

/**
 * A212775 Number of partitions of 2^(2^n) into powers of 2.
 * @author Gregory Morse
 */
public class A212775 extends RadixPartitions {

  /** Construct the sequence. */
  public A212775() {
    super(n -> 2, n -> Z.TWO.pow(Z.ONE.shiftLeft(n)));
  }
}
