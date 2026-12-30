package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A118830 2-adic continued fraction of zero, where a(n) = -1 if n is odd, 2*A006519(n/2) otherwise.
 * @author Gregory Morse
 */
public class A118830 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A118830() {
    super(1, new A118827(), Z::negate);
  }
}
