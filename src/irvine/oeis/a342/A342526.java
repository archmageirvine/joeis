package irvine.oeis.a342;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A342526 Heinz numbers of integer partitions with weakly decreasing first quotients.
 * @author Gregory Morse
 */
public class A342526 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342526() {
    super(true, p -> ratios(p, -1, false));
  }
}
