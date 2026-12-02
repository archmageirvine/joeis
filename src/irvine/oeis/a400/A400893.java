package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400893 Bipartition of the positive odd numbers depending on the parity of the 2-adic valuation A007814(3*k + 2). Here the part with odd valuation based on A400890.
 * @author Gregory Morse
 */
public class A400893 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400893() {
    super(1, new A400890(), v -> Z.TWO.multiply(v).add(1));
  }
}
