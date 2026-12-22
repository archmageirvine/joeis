package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticSequence;

/**
 * A101049 Number of partitions of n into parts having at most two prime-factors.
 * @author Gregory Morse
 */
public class A101049 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A101049() {
    super(1, false, p -> Functions.BIG_OMEGA.i(p) <= 2);
  }
}
