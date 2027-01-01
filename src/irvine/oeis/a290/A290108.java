package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.a268.A268819;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A290108 a(n) = A268819(n) mod 8.
 * @author Gregory Morse
 */
public class A290108 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A290108() {
    super(1, new A268819(), v -> v.and(Z.SEVEN));
  }
}
