package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343043 a(n) = A343042(n, n).
 * @author Gregory Morse
 */
public class A343043 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343043() {
    super(0, new A001477(), n -> MixedRadixLunar.multiply(n.longValueExact(), n.longValueExact(), false));
  }
}
