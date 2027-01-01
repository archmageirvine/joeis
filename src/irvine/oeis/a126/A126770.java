package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.a056.A056588;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A126770 Unsigned version of A056588.
 * @author Gregory Morse
 */
public class A126770 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A126770() {
    super(0, new A056588(), Z::abs);
  }
}
