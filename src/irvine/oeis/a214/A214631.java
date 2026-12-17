package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.partition.SolidTableauHook;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A214631 Number A(n,k) of solid standard Young tableaux of shape [[(n)^(k+1)],[n]^k]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214631 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return SolidTableauHook.count(n, k, k);
  }
}
