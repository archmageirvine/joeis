package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091253 Nonprimitive irreducible polynomials over GF(2) in binary format.
 * @author Gregory Morse
 */
public class A091253 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091253() {
    super(1, new A091252(), n -> new Z(n.toString(2)));
  }
}
