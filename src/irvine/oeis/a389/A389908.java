package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.a056.A056539;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389908 a(n) = min(n, A056539(n)), where A056539 reverses the bits in binary expansion of n and also complements them (0-&gt;1, 1-&gt;0) if n is even.
 * @author Gregory Morse
 */
public class A389908 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389908() {
    super(1, new A056539().skip(), (n, v) -> v.min(Z.valueOf(n)));
  }
}
