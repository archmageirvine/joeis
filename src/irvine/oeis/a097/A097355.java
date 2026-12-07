package irvine.oeis.a097;

import irvine.oeis.BoundedPartSizePartitions;

/**
 * A097355 Number of partitions of n into parts not greater than floor(log_2(n)).
 * @author Gregory Morse
 */
public class A097355 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A097355() {
    super(0, n -> n == 0 ? 0 : 31 - Integer.numberOfLeadingZeros(n), p -> true, true);
  }
}
