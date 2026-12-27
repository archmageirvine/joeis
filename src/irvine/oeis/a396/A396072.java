package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a013.A013936;

/**
 * A396072 Numbers not of the form Sum_{k=1..m} floor(m/k^2).
 * @author Gregory Morse
 */
public class A396072 extends ComplementSequence {

  /** Construct the sequence. */
  public A396072() {
    super(Z.ONE, new A013936());
  }
}
