package irvine.oeis.a401;

import irvine.oeis.a000.A000040;
import irvine.oeis.partition.InitialSupportPartitions;

/**
 * A401039 Number of partitions of n into consecutive initial prime numbers.
 * @author Gregory Morse
 */
public class A401039 extends InitialSupportPartitions {

  /** Construct the sequence. */
  public A401039() {
    super(new A000040());
  }
}
