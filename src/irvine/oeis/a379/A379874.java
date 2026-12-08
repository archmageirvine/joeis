package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379874 Nonpositive values in A377091, negated, in order of appearance and with offset 0.
 * @author Gregory Morse
 */
public class A379874 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379874() {
    super(0, new FilterSequence(0, new A377091(), k -> k.signum() <= 0), Z::negate);
  }
}
