package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A143481 a(n) = phi(A143480(n)) where phi(m) = A000010(m).
 * @author Gregory Morse
 */
public class A143481 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A143481() {
    super(1, new A143480(), k -> Functions.PHI.z(k));
  }
}
