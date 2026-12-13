package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256483 a(n) = A256482(n)/2 = (A254100(n) - A003309(n+1)) / 2.
 * @author Gregory Morse
 */
public class A256483 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256483() {
    super(1, new A256482(), Z::divide2);
  }
}
