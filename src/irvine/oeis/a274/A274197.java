package irvine.oeis.a274;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A274197 Row sums of the array A274196, defined by g(n,k) = 1 for n &gt;= 0; g(n,k) = 0 if k &gt; n; g(n,k) = g(n-1,k-1) + g(n-1,4k) for n &gt; 0, k &gt; 1.
 * @author Gregory Morse
 */
public class A274197 extends RowSumSequence {

  /** Construct the sequence. */
  public A274197() {
    super(0, new A274196());
  }
}
