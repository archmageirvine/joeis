package irvine.oeis.a224;

import irvine.oeis.recur.UniqueMinimumSetPartitions;

/**
 * A224244 Number of set partitions of {1,2,...,n} such that the size of the smallest block is unique and it contains the element 1.
 * @author Gregory Morse
 */
public class A224244 extends UniqueMinimumSetPartitions {

  /** Construct the sequence. */
  public A224244() {
    super(true);
  }
}
