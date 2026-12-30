package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366285 a(n) = A366275(n) / gcd(n, A366275(n)), where A366275 is the Cat's tongue permutation.
 * @author Gregory Morse
 */
public class A366285 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366285() {
    super(0, new A366275(), (n, t) -> t.divide(t.gcd(Z.valueOf(n))));
  }
}
