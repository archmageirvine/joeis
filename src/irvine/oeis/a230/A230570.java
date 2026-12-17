package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230570 Number of nX7 0..4 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230570 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230570() {
    super(7, 5, false);
  }
}
