package irvine.oeis.a343;

import irvine.math.z.MixedRadixLunar;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343041 a(0) = 0 and for any n &gt; 0, a(n) = A343040(a(n-1), n).
 * @author Gregory Morse
 */
public class A343041 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343041() {
    super(0, new A001477(), n -> MixedRadixLunar.prefixSum(n.longValueExact(), false));
  }
}
