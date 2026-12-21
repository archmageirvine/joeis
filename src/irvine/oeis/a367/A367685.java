package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A367685 Numbers divisible by their multiset multiplicity kernel.
 * @author Gregory Morse
 */
public class A367685 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A367685() {
    super(1, 1, new A367580(), (n, v) -> Z.valueOf(n).mod(v).isZero());
  }
}
