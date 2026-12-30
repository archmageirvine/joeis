package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A138770 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} such that there are exactly k entries between the entries 1 and 2 (n&gt;=2, 0&lt;=k&lt;=n-2).
 * @author Gregory Morse
 */
public class A138770 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A138770() {
    super(2, 2, 1, (n, k) -> Functions.FACTORIAL.z(n - 2).multiply(2L * (n - k)));
  }
}
