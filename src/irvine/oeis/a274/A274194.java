package irvine.oeis.a274;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A274194 Row sums of the array A274193, defined by g(n,k) = 1 for n &gt;= 0; g(n,k) = 0 if k &gt; n; g(n,k) = g(n-1,k-1) + g(n-1,3k) for n &gt; 0, k &gt; 1.
 * @author Gregory Morse
 */
public class A274194 extends RowSumSequence {

  /** Construct the sequence. */
  public A274194() {
    super(0, new A274193());
  }
}
