package irvine.oeis.a186;

import irvine.oeis.triangle.ModularPartitionRegions;

/**
 * A186114 Triangle of regions and partitions of integers (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A186114 extends ModularPartitionRegions {

  /** Construct the sequence. */
  public A186114() {
    super(Statistic.REFLECTED);
  }
}
