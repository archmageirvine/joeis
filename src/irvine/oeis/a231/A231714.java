package irvine.oeis.a231;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A231714 Lower triangular region of A231713; A triangular table read by rows: T(n,k) = sum of absolute values of digit differences in the factorial base representations (A007623) of n and k, where (n, k) = (0,0), (1,0), (1,1), (2,0), (2,1), (2,2), ..., n &gt;= 0 and (0 &lt;= k &lt;= n).
 * digit differences in the factorial base representations (A007623) of n and k, where (n, k) = (0,0), (1,0), (1,1),
 * (2,0), (2,1), (2,2), ..., n &gt;= 0 and (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A231714 extends LambdaTriangle {

  /** Construct the sequence. */
  public A231714() {
    super(0, FactorialBaseDigits::absoluteDistance);
  }
}
