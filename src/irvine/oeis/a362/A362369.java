package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A362369 Triangle read by rows, T(n, k) = binomial(n, k) * k! * Stirling2(n-k, k), for n &gt;= 0 and 0 &lt;= k &lt;= n//2, where '//' denotes integer division.
 * @author Gregory Morse
 */
public class A362369 extends LambdaTable {

  /** Construct the sequence. */
  public A362369() {
    super(0, 0, n -> new Integer[] { 0, n / 2 }, (n, k) -> Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(k)).multiply(Functions.STIRLING2.z(n - k, k)));
  }
}
