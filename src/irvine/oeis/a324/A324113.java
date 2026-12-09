package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324113 a(n) = -1, 0 or +1 depending on whether A156552(n) is A000120-deficient, -perfect or -abundant: a(n) = sign(A324100(n)).
 * sign(A324100(n)).
 * @author Gregory Morse
 */
public class A324113 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324113() {
    super(new A324100(), v -> Z.valueOf(v.signum()));
  }
}
