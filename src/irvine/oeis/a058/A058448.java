package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058448 Squares composed of digits {0,5,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058448 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058448() {
    super(1, new A058447(), Z::square);
  }
}
