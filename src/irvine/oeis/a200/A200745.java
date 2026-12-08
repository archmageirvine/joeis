package irvine.oeis.a200;

import irvine.oeis.NondivisorPartPartitions;
import irvine.oeis.a000.A000009;

/**
 * A200745 Number of partitions of n into distinct non-divisors of n.
 * @author Gregory Morse
 */
public class A200745 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A200745() {
    super(d -> true, true, new A000009());
  }
}
