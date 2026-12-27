package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.a276.A276573;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278499 a(n) = A276573(n) modulo 4.
 * @author Gregory Morse
 */
public class A278499 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278499() {
    super(0, new A276573(), v -> Z.valueOf(v.mod(4)));
  }
}
