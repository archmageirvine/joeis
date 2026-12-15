package irvine.oeis.a349;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A349156
 * @author Gregory Morse
 */
public class A349156 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A349156() {
    super(0, true, p -> sum(p) % p.length != 0);
  }
}
