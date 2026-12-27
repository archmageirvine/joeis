package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A230779 Numbers which are uniquely decomposable into a sum of two squares, the unique decomposition being with two distinct nonzero squares.
 * @author Gregory Morse
 */
public class A230779 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230779() {
    super(1, 0, new A000161(), (n, v) -> Z.ONE.equals(v)
      && !Z.valueOf(n).isSquare() && ((n & 1) != 0 || !Z.valueOf(n / 2).isSquare()));
  }
}
