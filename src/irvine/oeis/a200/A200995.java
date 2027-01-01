package irvine.oeis.a200;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A200995 Numbers not expressible as a product of Lucas numbers.
 * @author Gregory Morse
 */
public class A200995 extends ComplementSequence {

  /** Construct the sequence. */
  public A200995() {
    super(1, Z.ONE, new A200381());
  }
}
