package irvine.oeis.a294;

import irvine.oeis.NondivisorPartPartitions;
import irvine.oeis.a000.A000700;

/**
 * A294142 Number of partitions of n into distinct odd parts that do not divide n.
 * @author Gregory Morse
 */
public class A294142 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A294142() {
    super(d -> (d & 1) != 0, true, new A000700());
  }
}
