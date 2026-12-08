package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292264 a(n) = n - A292944(n).
 * @author Gregory Morse
 */
public class A292264 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292264() {
    super(0, new A292944(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
