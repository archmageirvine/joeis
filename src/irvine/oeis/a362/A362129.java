package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a360.A360179;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362129 a(n) = A360179(n) mod 2.
 * @author Gregory Morse
 */
public class A362129 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362129() {
    super(1, new A360179(), t -> t.mod(Z.TWO));
  }
}
