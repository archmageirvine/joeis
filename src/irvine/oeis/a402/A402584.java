package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a345.A345998;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402584 a(n) = n - A345998(n), where A345998(n) = A344005(n)/gcd(A344005(n), n), and A344005(n) is the smallest positive integer m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A402584 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402584() {
    super(1, new A345998(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
