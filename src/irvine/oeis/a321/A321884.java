package irvine.oeis.a321;

import irvine.oeis.triangle.LambdaArray;

/**
 * A321884 Number A(n,k) of partitions of n into colored blocks of equal parts with colors from a set of size k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A321884 extends LambdaArray {

  /** Construct the sequence. */
  public A321884() {
    this(new A321878());
  }

  private A321884(final A321878 table) {
    super(0, table::labeled);
  }
}
