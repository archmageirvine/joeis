package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.a225.A225047;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353707 n appears in A121216 a(n) steps earlier than expected.
 * @author Gregory Morse
 */
public class A353707 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353707() {
    super(1, new A225047(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
