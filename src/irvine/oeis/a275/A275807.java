package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275807 a(n) = A275725(n)/2.
 * @author Gregory Morse
 */
public class A275807 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275807() {
    super(0, new A275725(), Z::divide2);
  }
}
