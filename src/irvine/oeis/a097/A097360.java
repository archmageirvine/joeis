package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A097360 Number of partitions of n into parts not less than the smallest prime factor of n.
 * @author Gregory Morse
 */
public class A097360 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A097360() {
    super(1, Functions.LPF::i, p -> true, false);
  }
}
