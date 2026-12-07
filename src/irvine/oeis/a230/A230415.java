package irvine.oeis.a230;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A230415 Square array T(i,j) giving the number of differing digits in the factorial base representations of i and j, for i &gt;= 0, j &gt;= 0, read by antidiagonals.
 * j, for i &gt;= 0, j &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A230415 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A230415() {
    super(1, FactorialBaseDigits::hammingDistance);
  }
}
