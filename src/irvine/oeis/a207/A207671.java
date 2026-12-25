package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A207671 Numbers in ternary representation that match nonzero polynomials with all coefficients in {0,1,2} that are irreducible modulo 3.
 * @author Gregory Morse
 */
public class A207671 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A207671() {
    super(1, new A207669(), v -> new Z(v.toString(3)));
  }
}
