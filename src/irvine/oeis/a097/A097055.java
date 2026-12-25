package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.DistinctSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A097055 Numbers n such that the interval n^2 &lt; x &lt; (n+1)^2 contains at least one nonsquare perfect power A097054.
 * @author Gregory Morse
 */
public class A097055 extends DistinctSequence {

  /** Construct the sequence. */
  public A097055() {
    super(1, new SimpleTransformSequence(1, new A097054(), Z::sqrt));
  }
}
