package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A257292 Numbers whose square can be written as the sum of two consecutive nonsquares.
 * @author Gregory Morse
 */
public class A257292 extends ComplementSequence {

  /** Construct the sequence. */
  public A257292() {
    super(1, Z.ZERO, new A257282());
  }
}
