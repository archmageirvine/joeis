package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a341.A341040;

/**
 * A248509 Length of longest sequence of distinct nonzero squares summing to n, or 0 if no such sequence exists.
 * @author Gregory Morse
 */
public class A248509 extends Sequence1 {

  private final A341040 mSquares = new A341040();
  private int mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(mSquares.maxParts(++mN));
  }
}
