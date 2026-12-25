package irvine.oeis.a238;

import irvine.oeis.a063.A063008;
import irvine.oeis.recur.OrderedFactorizationCount;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A238975 Number of perfect partitions in canonical order.
 * @author Gregory Morse
 */
public class A238975 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A238975() {
    super(0, new A063008(), OrderedFactorizationCount::count);
  }
}
