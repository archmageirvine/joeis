package irvine.oeis.a231;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A231108 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231108 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A231108() {
    super(4, true, true);
  }
}
