package irvine.oeis.a294;

import irvine.oeis.NondivisorPartPartitions;
import irvine.oeis.a000.A000009;

/**
 * A294141 Number of partitions of n into odd parts that do not divide n.
 * @author Gregory Morse
 */
public class A294141 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A294141() {
    super(d -> (d & 1) != 0, false, new A000009());
  }
}
