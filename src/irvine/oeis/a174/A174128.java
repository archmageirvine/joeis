package irvine.oeis.a174;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A174128 Irregular triangle read by rows: row n (n &gt; 0) is the expansion of Sum_{m=1..n} A001263(n,m)*x^(m - 1)*(1 - x)^(n - m).
 * @author Gregory Morse
 */
public class A174128 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A174128() {
    super(1, 1, n -> bernstein(n - 1, j -> narayana(n, j + 1)));
  }
}
