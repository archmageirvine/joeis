package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A114729 One of a family of six fractal sequences that transform to each other.
 * @author Gregory Morse
 */
public class A114729 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A114729() {
    super(1, new FilterSequence(1, new A114730(), t -> !Z.ONE.equals(t)), t -> t.subtract(1));
  }
}
