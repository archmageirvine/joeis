package irvine.oeis.a317;

import irvine.oeis.HeinzWords;
import irvine.oeis.recur.PartitionCoarsenings;

/**
 * A317143 In the ranked poset of integer partitions ordered by refinement, row n lists the Heinz numbers of integer partitions finer (less) than or equal to the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A317143 extends HeinzWords {

  /** Construct the sequence. */
  public A317143() {
    super(1, PartitionCoarsenings::refinementRow);
  }
}
