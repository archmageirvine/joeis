package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230685 Number of nX6 0..6 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 7, and upper left element zero.
 * @author Gregory Morse
 */
public class A230685 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230685() {
    super(6, 7, false);
  }
}
