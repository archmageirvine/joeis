package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.array.BinaryBoundary;

/**
 * A286209 Number of n X 1 0..1 arrays with the number of 1's king-move adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A286209 extends BinaryBoundary {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A286209() {
    super(1, 2, true, true, true, true);
    setOffset(0);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return super.next();
  }
}
