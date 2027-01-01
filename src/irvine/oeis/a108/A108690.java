package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.a080.A080160;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108690 Square roots of the terms in A080160.
 * @author Gregory Morse
 */
public class A108690 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A108690() {
    super(1, new A080160(), Z::sqrt);
  }
}
