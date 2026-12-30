package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A138771 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} whose 2nd cycle has k entries; each cycle is written with the smallest element first and cycles are arranged in increasing order of their first elements (n&gt;=1; 0&lt;=k&lt;=n-1). For example, 1432=(1)(24)(3) has 2 entries in the 2nd cycle; 3421=(1324) has 0 entries in the 2nd cycle.
 * @author Gregory Morse
 */
public class A138771 extends Triangle {

  /** Construct the sequence. */
  public A138771() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Functions.FACTORIAL.z(n) : get(n - 1, k).multiply(n).add(Functions.FACTORIAL.z(n - 1));
  }
}
