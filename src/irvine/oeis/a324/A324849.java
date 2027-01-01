package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A324849 Positive integers divisible by none of their prime indices &gt; 1.
 * @author Gregory Morse
 */
public class A324849 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324849() {
    super(1, 1, new A324848(true, true), Z::isZero);
  }
}
