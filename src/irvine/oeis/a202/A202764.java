package irvine.oeis.a202;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A202764 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,0,2,1,1,1,2 for x=0,1,2,3,4,5,6.
 * 3,0,2,1,1,1,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A202764 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A202764() {
    super(3, 0, 2, 1, 1, 1, 2);
  }
}
