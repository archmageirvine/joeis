package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058432 Squares composed of digits {0,3,6}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058432 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058432() {
    super(1, new A058431(), Z::square);
  }
}
