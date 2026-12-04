package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207153 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,0,2,1,1,1 for x=0,1,2,3,4,5,6.
 * 5,0,0,2,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207153 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207153() {
    super(5, 0, 0, 2, 1, 1, 1);
  }
}
