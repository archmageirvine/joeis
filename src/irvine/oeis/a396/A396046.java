package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a013.A013937;

/**
 * A396046 Numbers not of the form Sum_{k=1..m} floor(m/k^3).
 * @author Gregory Morse
 */
public class A396046 extends ComplementSequence {

  /** Construct the sequence. */
  public A396046() {
    super(Z.ONE, new A013937());
  }
}
