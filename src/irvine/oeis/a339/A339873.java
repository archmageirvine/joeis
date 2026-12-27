package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.a143.A143771;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A339873 a(n) = 1 + n - A143771(n).
 * @author Gregory Morse
 */
public class A339873 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A339873() {
    super(2, new A143771().skip(1), (n, v) -> Z.valueOf(n + 1L).subtract(v));
  }
}
