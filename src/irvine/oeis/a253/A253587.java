package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.transform.TernaryWord;
import irvine.oeis.triangle.Triangle;

/**
 * A253587 The sum of the i-th ternary digits of n, k, and T(n,k) equals 0 (mod 3) for each i&gt;=0 (leading zeros included); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A253587 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    return TernaryWord.component(n, k, 0);
  }
}
