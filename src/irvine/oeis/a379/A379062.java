package irvine.oeis.a379;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379062 First differences of A377091, as in A379061, but take the square root of the magnitude of the difference, keeping the sign.
 * keeping the sign.
 * @author Gregory Morse
 */
public class A379062 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379062() {
    super(new DifferenceSequence(0, new A377091()), d -> d.abs().sqrt().multiply(d.signum()));
  }
}
