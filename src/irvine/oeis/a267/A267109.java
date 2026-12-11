package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A267109 a(n) = A080791(A267111(n)).
 * @author Gregory Morse
 */
public class A267109 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A267109() {
    super(1, new A267111(), n -> Z.valueOf(n.bitLength() - n.bitCount()));
  }
}
