package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058420 Squares composed of digits {0,1,7}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058420 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058420() {
    super(1, new A058419(), Z::square);
  }
}
