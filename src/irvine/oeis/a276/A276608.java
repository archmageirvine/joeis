package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276608 a(n) = A276607(n) / 2.
 * @author Gregory Morse
 */
public class A276608 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276608() {
    super(1, new A276607(), Z::divide2);
  }
}
