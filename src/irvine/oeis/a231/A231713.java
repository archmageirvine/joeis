package irvine.oeis.a231;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A231713 Square array A(i,j) = the sum of absolute values of digit differences in the matching positions of the factorial base representations of i and j, for i &gt;= 0, j &gt;= 0, read by antidiagonals.
 * factorial base representations of i and j, for i &gt;= 0, j &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A231713 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A231713() {
    super(1, FactorialBaseDigits::absoluteDistance);
  }
}
