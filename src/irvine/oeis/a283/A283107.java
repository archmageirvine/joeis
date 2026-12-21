package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A283107 Numbers k such that tau(4*(k - 1)) is prime.
 * @author Gregory Morse
 */
public class A283107 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A283107() {
    super(1, new A000040().skip(1), p -> Z.ONE.shiftLeft(p.intValueExact() - 3).add(1));
  }
}
