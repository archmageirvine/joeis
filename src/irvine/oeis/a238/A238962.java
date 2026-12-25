package irvine.oeis.a238;

import irvine.oeis.a036.A036035;
import irvine.oeis.recur.OrderedFactorizationCount;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A238962 Number of perfect partitions in graded colexicographic order.
 * @author Gregory Morse
 */
public class A238962 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A238962() {
    super(0, new A036035(), OrderedFactorizationCount::count);
  }
}
