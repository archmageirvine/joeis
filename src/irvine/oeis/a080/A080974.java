package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080974 A063171-encoding of the "Moose trees".
 * @author Gregory Morse
 */
public class A080974 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080974() {
    super(0, new A080973(), t -> new Z(t.toString(2)));
  }
}
