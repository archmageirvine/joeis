package irvine.oeis.a398;

import irvine.oeis.SquareDistancePrefixSequence;

/**
 * A398498 Let S(n) denote the sequence (b(i), i=0..n) sorted into increasing order, where b is A377091. Since 0 is in S(n), S(n) contains a maximal string of consecutive numbers that starts with a nonpositive term and ends with a nonnegative term. The present sequence is an irregular triangle, read by rows, in which row n is this maximal string.
 * in S(n), S(n) contains a maximal string of consecutive numbers that starts with a nonpositive term and ends with
 * a nonnegative term. The present sequence is an irregular triangle, read by rows, in which row n is this maximal
 * string.
 * @author Gregory Morse
 */
public class A398498 extends SquareDistancePrefixSequence {

  /** Construct the sequence. */
  public A398498() {
    super(0, Measure.CENTRAL_WORD);
  }
}
