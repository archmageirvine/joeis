package irvine.oeis.a127;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A127768 Row sums of the inverse of number triangle A(n,k) = 1/C(n) if k &lt;= n &lt;= 2k, 0 otherwise, where C(n) = A000108(n).
 * @author Gregory Morse
 */
public class A127768 extends RowSumSequence {

  /** Construct the sequence. */
  public A127768() {
    super(0, new A127767());
  }
}
