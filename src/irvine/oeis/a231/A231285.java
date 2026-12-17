package irvine.oeis.a231;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A231285 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231285 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A231285() {
    super(4, true, false);
  }
}
