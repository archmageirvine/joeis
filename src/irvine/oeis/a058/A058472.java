package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058472 Squares composed of digits {7,8,9}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058472 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058472() {
    super(1, new A058471(), Z::square);
  }
}
