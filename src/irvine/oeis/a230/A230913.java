package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230913 Number of nX6 0..7 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 8, and upper left element zero.
 * @author Gregory Morse
 */
public class A230913 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230913() {
    super(6, 8, false);
  }
}
