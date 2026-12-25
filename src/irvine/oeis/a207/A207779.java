package irvine.oeis.a207;

import irvine.oeis.triangle.ModularPartitionRegions;

/**
 * A207779 Largest part plus the number of parts of the n-th region of the modular table of partitions.
 * @author Gregory Morse
 */
public class A207779 extends ModularPartitionRegions {

  /** Construct the sequence. */
  public A207779() {
    super(Statistic.SUM);
  }
}
