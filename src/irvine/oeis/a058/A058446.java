package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058446 Squares composed of digits {0,5,6}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058446 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058446() {
    super(1, new A058445(), Z::square);
  }
}
