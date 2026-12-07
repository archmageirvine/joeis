package irvine.oeis.a339;

import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339222 Number of partitions of n into parts &gt;= 2 where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339222 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339222() {
    super(n -> n >= 2);
  }
}
