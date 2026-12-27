package irvine.oeis.a172;

import irvine.oeis.a000.A000045;
import irvine.oeis.partition.InitialSupportPartitions;

/**
 * A172491 Number of partitions of n into consecutive initial Fibonacci numbers.
 * @author Gregory Morse
 */
public class A172491 extends InitialSupportPartitions {

  /** Construct the sequence. */
  public A172491() {
    super(new A000045().skip());
  }
}
