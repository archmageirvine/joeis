package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333849 a(n) = gcd(A333848(n), 2*(2*n+1)), for n &gt;= 0.
 * @author Gregory Morse
 */
public class A333849 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333849() {
    super(0, new A333848(), (n, v) -> v.gcd(Z.valueOf(4L * n + 2)));
  }
}
