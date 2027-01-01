package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A158606 Last digit of A158605(n).
 * @author Gregory Morse
 */
public class A158606 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A158606() {
    super(1, new A158605(), v -> v.mod(Z.TEN));
  }
}
