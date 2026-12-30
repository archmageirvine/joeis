package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A344880 a(n) = 1 if for all proper divisors d of n, A011772(d) &lt; A011772(n), otherwise 0.
 * @author Gregory Morse
 */
public class A344880 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A344880() {
    super(1, (t, n) -> t.equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO, new A344758());
  }
}
