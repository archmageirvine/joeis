package irvine.oeis.a110;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A110246 Second column of number triangle A110245.
 * @author Gregory Morse
 */
public class A110246 extends PrependSequence {

  /** Construct the sequence. */
  public A110246() {
    super(0, new TriangleSelector(1, new A110245(), 0, n -> new int[] {n, 1}), 0);
  }
}
