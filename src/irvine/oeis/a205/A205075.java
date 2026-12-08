package irvine.oeis.a205;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A205075 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,4,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * 6,4,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A205075 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A205075() {
    super(6, 4, 2, 0, 2, 0, 2);
  }
}
