package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327502 a(n) = n/A327501(n), where A327501(n) is the maximum divisor of n that is 1 or not a perfect power.
 * @author Gregory Morse
 */
public class A327502 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327502() {
    super(1, new A327501(), (n, d) -> Z.valueOf(n).divide(d));
  }
}
