package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.a254.A254077;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257585 A254077(n) mod 2.
 * @author Gregory Morse
 */
public class A257585 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257585() {
    super(1, new A254077(), v -> v.mod(Z.TWO));
  }
}
