package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091254 Reducible polynomials over GF(2) in binary format.
 * @author Gregory Morse
 */
public class A091254 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091254() {
    super(1, new A091242(), n -> new Z(n.toString(2)));
  }
}
