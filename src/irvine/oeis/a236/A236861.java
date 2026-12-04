package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A236861 Characteristic function of A236841 (A234741): a(n) = 1 if n is a result of downward remultiplication (N -&gt; GF(2)[X]) of some number, 0 otherwise.
 * -&gt; GF(2)[X]) of some number, 0 otherwise.
 * @author Gregory Morse
 */
public class A236861 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A236861() {
    super(0, new A236833(), n -> n.isZero() ? Z.ZERO : Z.ONE);
  }
}
