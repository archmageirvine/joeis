package irvine.oeis.a278;

import irvine.oeis.PrependSequence;
import irvine.oeis.a065.A065358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278603 A prime mountain: peaks and valleys beyond the origin correspond to prime abscissa (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A278603 extends PrependSequence {

  /** Construct the sequence. */
  public A278603() {
    super(0, new SimpleTransformSequence(1, new A065358(), v -> v.add(1)), 0);
  }
}
