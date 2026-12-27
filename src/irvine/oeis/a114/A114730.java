package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A114730 One of a family of fractal sequences that transforms into each other.
 * @author Gregory Morse
 */
public class A114730 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A114730() {
    super(1, new FilterSequence(1, new A114731(), t -> !Z.ONE.equals(t)), t -> t.subtract(1));
  }
}
