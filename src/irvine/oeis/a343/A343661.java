package irvine.oeis.a343;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A343661 Sum of numbers of y-multisets of divisors of x for each x &gt;= 1, y &gt;= 0, x + y = n.
 * @author Gregory Morse
 */
public class A343661 extends RowSumSequence {

  /** Construct the sequence. */
  public A343661() {
    super(1, new A343658());
  }
}
