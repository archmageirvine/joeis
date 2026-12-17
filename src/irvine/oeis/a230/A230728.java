package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230728 Number of nX6 0..5 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230728 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230728() {
    super(6, 6, false);
  }
}
