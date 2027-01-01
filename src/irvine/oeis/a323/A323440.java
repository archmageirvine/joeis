package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a324.A324852;

/**
 * A323440 Numbers divisible by exactly one of their distinct prime indices.
 * @author Gregory Morse
 */
public class A323440 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A323440() {
    super(1, 1, new A324852(), Z::isOne);
  }
}
