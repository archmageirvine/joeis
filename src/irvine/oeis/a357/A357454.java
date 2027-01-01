package irvine.oeis.a357;

import irvine.oeis.a001.A001591;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A357454 Number of partitions of n into pentanacci numbers 1,2,4,8,16,31, ... (A001591).
 * @author Gregory Morse
 */
public class A357454 extends PartSizePartitions {

  /** Construct the sequence. */
  public A357454() {
    super(0, new A001591().skip(5));
  }
}
