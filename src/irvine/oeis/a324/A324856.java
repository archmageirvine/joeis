package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A324856 Numbers divisible by exactly one of their prime indices.
 * @author Gregory Morse
 */
public class A324856 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324856() {
    super(1, 1, new A324848(), Z::isOne);
  }
}
