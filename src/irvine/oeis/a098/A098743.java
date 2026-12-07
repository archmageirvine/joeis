package irvine.oeis.a098;

import irvine.oeis.NondivisorPartPartitions;
import irvine.oeis.a000.A000041;

/**
 * A098743 Number of partitions of n into aliquant parts (i.e., parts that do not divide n).
 * @author Gregory Morse
 */
public class A098743 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A098743() {
    super(d -> true, false, new A000041());
  }
}
