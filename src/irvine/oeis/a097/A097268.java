package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A097268 Numbers that are both the sum of two nonzero squares and the difference of two nonzero squares.
 * @author Gregory Morse
 */
public class A097268 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A097268() {
    super(1, 0, new A000161(), (n, v) -> (n & 3) != 2 && n != 1 && n != 4
      && v.compareTo(Z.valueOf(Z.valueOf(n).isSquare() ? 1 : 0)) > 0);
  }
}
