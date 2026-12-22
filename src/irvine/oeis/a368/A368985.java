package irvine.oeis.a368;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SquarePartitionCounts;

/**
 * A368985 a(n) = sum of the side lengths of the minimum containing squares of all partitions of n.
 * @author Gregory Morse
 */
public class A368985 extends LambdaSequence {

  /** Construct the sequence. */
  public A368985() {
    super(0, new SquarePartitionCounts()::total);
  }
}
