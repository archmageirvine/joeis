package irvine.oeis.a319;

import irvine.oeis.recur.PartitionReductions;

/**
 * A319907 Number of distinct integers that can be obtained by iteratively adding any two or multiplying any two non-1 parts of an integer partition until only one part remains, starting with the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A319907 extends PartitionReductions {

  /** Construct the sequence. */
  public A319907() {
    super(Result.SINGLETONS, false);
  }
}
