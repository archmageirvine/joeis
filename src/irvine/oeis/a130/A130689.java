package irvine.oeis.a130;

import irvine.oeis.LargestPartDivisorPartitions;

/**
 * A130689 Number of partitions of n such that every part divides the largest part; a(0) = 1.
 * @author Gregory Morse
 */
public class A130689 extends LargestPartDivisorPartitions {

  /** Construct the sequence. */
  public A130689() {
    super(false, 1);
  }
}
