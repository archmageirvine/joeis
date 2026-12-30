package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A118821 2-adic continued fraction of zero, where a(n) = 2 if n is odd, -A006519(n/2) otherwise.
 * @author Gregory Morse
 */
public class A118821 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A118821() {
    super(1, new A118824(), Z::negate);
  }
}
