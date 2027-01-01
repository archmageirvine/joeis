package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.a302.A302291;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138904 Number of rotational symmetries in the binary expansion of a number.
 * @author Gregory Morse
 */
public class A138904 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138904() {
    super(0, new A302291(), (k, n) -> Z.valueOf(Integer.toBinaryString(k).length()).divide(n));
  }
}
