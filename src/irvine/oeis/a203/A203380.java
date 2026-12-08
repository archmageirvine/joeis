package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203380 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,0,3,0,0,0,0 for x=0,1,2,3,4,5,6.
 * 2,0,3,0,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203380 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203380() {
    super(true, 2, 0, 3, 0, 0, 0, 0);
  }
}
