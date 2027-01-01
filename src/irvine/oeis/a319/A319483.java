package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.a128.A128921;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319483 a(n) = A128921(n)^2.
 * @author Gregory Morse
 */
public class A319483 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319483() {
    super(1, new A128921(), Z::square);
  }
}
