package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A143483 a(n) = phi(A143482(n)) where phi(m) = A000010(m).
 * @author Gregory Morse
 */
public class A143483 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A143483() {
    super(1, new A143482(), k -> Functions.PHI.z(k));
  }
}
