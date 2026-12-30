package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A349494 a(n) is the maximum of A000120(k)*A000120(n/k) for divisors k of n.
 * @author Gregory Morse
 */
public class A349494 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A349494() {
    super(1, Z.ZERO, Z::max, (n, d) -> Z.valueOf((long) d.bitCount() * n.divide(d).bitCount()));
  }
}
