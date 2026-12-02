package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A345111 a(n) = n + A345110(n).
 * @author Gregory Morse
 */
public class A345111 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A345111() {
    super(0, new A345110(), (n, v) -> Z.valueOf(n).add(v));
  }
}
