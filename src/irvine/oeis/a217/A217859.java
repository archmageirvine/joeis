package irvine.oeis.a217;

import irvine.oeis.a002.A002861;
import irvine.oeis.a331.A331123;

/**
 * A217859 Triangular array read by rows. T(n,k) is the number of functions on n unlabeled nodes that have exactly k unique components (n &gt;= 1, k &gt;= 1).
 * @author Gregory Morse
 */
public class A217859 extends A331123 {

  /** Construct the sequence. */
  public A217859() {
    super(1, new A002861());
  }
}
