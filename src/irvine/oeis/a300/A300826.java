package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.a125.A125746;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300826 a(n) = n/A125746(n), where A125746(n) gives the smallest divisor d of n such that the sum which includes d and all smaller divisors is &gt;= n.
 * @author Gregory Morse
 */
public class A300826 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A300826() {
    super(1, new A125746(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
