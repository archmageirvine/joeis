package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A058454 Squares composed of digits {0,7,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058454 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A058454() {
    super(1, new A058453(), Z::square);
  }
}
