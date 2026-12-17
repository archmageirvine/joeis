package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324749 Number of strict integer partitions of n containing no part &gt; 1 whose prime indices all belong to the partition.
 * @author Gregory Morse
 */
public class A324749 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324749() {
    super(true, true, Mode.MISSING);
  }
}
