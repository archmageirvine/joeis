package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A094521 a(n) = gcd(n, A094457(n)).
 * @author Gregory Morse
 */
public class A094521 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A094521() {
    super(2, new A094457(), (n, v) -> v.gcd(Z.valueOf(n)));
  }
}
