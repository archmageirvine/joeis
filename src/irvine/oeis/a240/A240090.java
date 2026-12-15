package irvine.oeis.a240;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A240090
 * @author Gregory Morse
 */
public class A240090 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A240090() {
    super(1, false, p -> squares(p) % sum(p) == 0);
  }
}
