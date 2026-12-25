package irvine.oeis.a357;

import irvine.oeis.recur.PartitionReductions;

/**
 * A357858 Number of integer partitions that can be obtained by iteratively adding and multiplying together parts of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A357858 extends PartitionReductions {

  /** Construct the sequence. */
  public A357858() {
    super(Result.ALL, true);
  }
}
