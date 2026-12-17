package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230914 Number of nX7 0..7 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 8, and upper left element zero.
 * @author Gregory Morse
 */
public class A230914 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230914() {
    super(7, 8, false);
  }
}
