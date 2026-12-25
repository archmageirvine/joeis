package irvine.oeis.a319;

import irvine.oeis.recur.PartitionReductions;

/**
 * A319841 Number of distinct positive integers that can be obtained by iteratively adding or multiplying together parts of the integer partition with Heinz number n until only one part remains.
 * @author Gregory Morse
 */
public class A319841 extends PartitionReductions {

  /** Construct the sequence. */
  public A319841() {
    super(Result.SINGLETONS, true);
  }
}
