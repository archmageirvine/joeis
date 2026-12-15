package irvine.oeis.a357;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A357709
 * @author Gregory Morse
 */
public class A357709 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A357709() {
    super(0, true, p -> 2 * alternating(p) == p.length);
  }
}
