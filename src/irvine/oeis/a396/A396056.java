package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a013.A013938;

/**
 * A396056 Numbers not of the form Sum_{k=1..m} floor(m/k^4).
 * @author Gregory Morse
 */
public class A396056 extends ComplementSequence {

  /** Construct the sequence. */
  public A396056() {
    super(Z.ONE, new A013938());
  }
}
