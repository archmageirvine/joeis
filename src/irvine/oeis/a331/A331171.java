package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331171 a(n) = min(n, A225901(n)), where A225901 is factorial base flip.
 * @author Gregory Morse
 */
public class A331171 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331171() {
    super(0, new A225901(), (n, v) -> Z.valueOf(n).min(v));
  }
}
