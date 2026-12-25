package irvine.oeis.a228;

import irvine.math.z.Z;

/**
 * A228892 Triangular array read by rows.  T(n,k) is the number of 2-colored labeled graphs on n nodes with exactly k connected components; n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A228892 extends A228859 {
  @Override
  public Z triangleElement(final int n, final int k) {
    return super.triangleElement(n, k).shiftLeft(k);
  }
}
