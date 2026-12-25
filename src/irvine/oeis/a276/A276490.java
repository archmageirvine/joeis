package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a210.A210472;

/**
 * A276490 Number of paths starting at {n}^n to a border position where one component equals 0 using steps that decrement one component by 1.
 * @author Gregory Morse
 */
public class A276490 extends Sequence0 {

  private final A210472 mArray = new A210472();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mArray.matrixElement(mN, mN);
  }
}
