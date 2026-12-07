package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343047 a(n) = A343046(n, n).
 * @author Gregory Morse
 */
public class A343047 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343047() {
    super(0, new A001477(), n -> MixedRadixLunar.multiply(n.longValueExact(), n.longValueExact(), true));
  }
}
