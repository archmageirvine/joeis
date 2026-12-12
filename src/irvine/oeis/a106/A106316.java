package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A106316 Remainder of the harmonic residue of n when divided by n.
 * @author Gregory Morse
 */
public class A106316 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A106316() {
    super(1, (k, n) -> k.mod(Z.valueOf(n)), new A106315());
  }
}
