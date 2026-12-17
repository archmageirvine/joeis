package irvine.oeis.a231;

import irvine.oeis.array.FourColorNeighbors;

/**
 * A231080 T(n,k) = number of n X k 0..3 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231080 extends FourColorNeighbors {

  /** Construct the sequence. */
  public A231080() {
    super(false);
  }
}
