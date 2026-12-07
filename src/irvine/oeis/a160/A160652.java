package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a134.A134028;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160652 Express n in balanced ternary, then reverse the digits, leaving any trailing zeros alone.
 * @author Gregory Morse
 */
public class A160652 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160652() {
    super(0, new A134028(), (n, v) -> v.multiply(Z.THREE.pow(Functions.VALUATION.i(n, 3))));
  }
}
