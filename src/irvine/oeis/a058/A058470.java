package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058470 Squares composed of digits {5,8,9}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058470 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058470() {
    super(1, new A058469(), Z::square);
  }
}
