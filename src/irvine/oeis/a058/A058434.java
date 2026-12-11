package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058434 Squares composed of digits {0,3,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058434 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058434() {
    super(1, new A058433(), Z::square);
  }
}
