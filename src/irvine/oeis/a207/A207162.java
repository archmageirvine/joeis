package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207162 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,3,2,2,0,0,0 for x=0,1,2,3,4,5,6.
 * 1,3,2,2,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207162 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207162() {
    super(1, 3, 2, 2, 0, 0, 0);
  }
}
