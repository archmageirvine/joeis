package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230729 Number of nX7 0..5 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230729 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230729() {
    super(7, 6, false);
  }
}
