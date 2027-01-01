package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327402 Quotient of n over the maximum stable divisor of n.
 * @author Gregory Morse
 */
public class A327402 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327402() {
    super(1, new A327393(), (n, d) -> Z.valueOf(n).divide(d));
  }
}
