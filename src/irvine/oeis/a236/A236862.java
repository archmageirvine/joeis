package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A236862 Characteristic function for A236842 (A234742): a(n) = 1, if n is a result of "upward" remultiplication (GF(2)[X] -&gt; N) of some number, 0 otherwise.
 * (GF(2)[X] -&gt; N) of some number, 0 otherwise.
 * @author Gregory Morse
 */
public class A236862 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A236862() {
    super(0, new A236853(), n -> n.isZero() ? Z.ZERO : Z.ONE);
  }
}
