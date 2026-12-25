package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A207968 Ternary numbers that match irreducible polynomials over {0,1,2}.
 * @author Gregory Morse
 */
public class A207968 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A207968() {
    super(1, new A207966(), v -> new Z(v.toString(3)));
  }
}
