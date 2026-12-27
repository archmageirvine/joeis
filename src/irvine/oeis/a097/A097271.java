package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A097271 Numbers that are neither the sum of two nonzero squares nor the difference of two nonzero squares.
 * @author Gregory Morse
 */
public class A097271 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A097271() {
    super(1, 1, new A000161().skip(1), (n, v) -> ((n & 3) == 2 || n == 1 || n == 4)
      && v.equals(Z.valueOf(Z.valueOf(n).isSquare() ? 1 : 0)));
  }
}
