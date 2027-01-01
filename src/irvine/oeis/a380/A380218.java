package irvine.oeis.a380;

import irvine.oeis.a001.A001055;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380218 Number of integer partitions of n with product n+1.
 * @author Gregory Morse
 */
public class A380218 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A380218() {
    super(0, new A001055(), (n, v) -> n == 0 ? v : v.subtract(n == 3 ? 2 : 1));
  }
}
