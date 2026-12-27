package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.a339.A339312;

/**
 * A361394 Number of integer partitions of n where 2*(number of distinct parts) &gt;= (number of parts).
 * @author Gregory Morse
 */
public class A361394 extends A339312 {

  /** Construct the sequence. */
  public A361394() {
    super(0, Z.ONE, (k, d) -> 2 * d >= k ? 1 : 0);
  }
}
