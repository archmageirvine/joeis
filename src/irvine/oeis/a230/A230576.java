package irvine.oeis.a230;

import irvine.oeis.array.SlantedSuccessorColorings;

/**
 * A230576 Number of 7 X n 0..4 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230576 extends SlantedSuccessorColorings {

  /** Construct the sequence. */
  public A230576() {
    super(7, 5, true);
  }
}
