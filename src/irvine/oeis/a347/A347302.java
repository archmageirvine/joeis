package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A347302 a(n) = 3^n - lcm{1..n}, with a(0) = 0.
 * @author Gregory Morse
 */
public class A347302 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A347302() {
    super(0, new A003418(), (n, v) -> Z.THREE.pow(n).subtract(v));
  }
}
