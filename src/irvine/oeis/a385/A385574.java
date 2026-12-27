package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.a339.A339312;

/**
 * A385574 Number of integer partitions of n with the same number of adjacent equal parts as adjacent unequal parts.
 * @author Gregory Morse
 */
public class A385574 extends A339312 {

  /** Construct the sequence. */
  public A385574() {
    super(0, Z.ONE, (k, d) -> k - d == d - 1 ? 1 : 0);
  }
}
