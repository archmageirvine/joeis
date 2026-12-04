package irvine.oeis.a230;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A230417 Lower triangular region of A230415, a triangular table read by rows: T(n, k) tells in how many digit positions the factorial base representations (A007623) of n and k differ, where (n, k) = (0,0), (1,0), (1,1), (2,0), (2,1), (2,2), ..., n &gt;= 0 and (0 &lt;= k &lt;= n).
 * positions the factorial base representations (A007623) of n and k differ, where (n, k) = (0,0), (1,0), (1,1),
 * (2,0), (2,1), (2,2), ..., n &gt;= 0 and (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A230417 extends LambdaTriangle {

  /** Construct the sequence. */
  public A230417() {
    super(0, FactorialBaseDigits::hammingDistance);
  }
}
