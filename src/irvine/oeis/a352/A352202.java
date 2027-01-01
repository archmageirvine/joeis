package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.a115.A115510;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A352202 a(n) = binary weight of A115510(n).
 * @author Gregory Morse
 */
public class A352202 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A352202() {
    super(1, new A115510(), n -> Z.valueOf(n.bitCount()));
  }
}
