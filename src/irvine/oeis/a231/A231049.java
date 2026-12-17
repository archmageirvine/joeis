package irvine.oeis.a231;

import irvine.oeis.array.FourColorNeighbors;

/**
 * A231049 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231049 extends FourColorNeighbors {

  /** Construct the sequence. */
  public A231049() {
    super(true);
  }
}
