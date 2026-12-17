package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.partition.SolidTableauHook;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A214722 Number A(n,k) of solid standard Young tableaux of shape [[{n}^k],[n]]; square array A(n,k), n&gt;=0, k&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214722 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A214722() {
    super(0, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return SolidTableauHook.count(n, k - 1, 1);
  }
}
