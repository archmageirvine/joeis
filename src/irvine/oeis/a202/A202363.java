package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A202363 Triangular array read by rows: T(n,k) is the number of inversion pairs ( p(i) &lt; p(j) with i&gt;j ) that are separated by exactly k elements in all n-permutations (where the permutation is represented in one line notation); n&gt;=2, 0&lt;=k&lt;=n-2.
 * @author Gregory Morse
 */
public class A202363 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A202363() {
    super(2, 2, 1, 0, n -> n - 2, (n, k) -> Functions.FACTORIAL.z(n).multiply(n - k - 1L).divide2());
  }
}
