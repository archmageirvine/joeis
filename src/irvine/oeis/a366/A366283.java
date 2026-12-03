package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366283 a(n) = gcd(n, A366275(n)), where A366275 is the Cat's tongue permutation.
 * @author Gregory Morse
 */
public class A366283 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366283() {
    super(0, new A366275(), (n, v) -> v.gcd(Z.valueOf(n)));
  }
}
