package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A324846 Positive integers divisible by none of their prime indices.
 * @author Gregory Morse
 */
public class A324846 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324846() {
    super(1, 1, new A324848(), Z::isZero);
  }
}
