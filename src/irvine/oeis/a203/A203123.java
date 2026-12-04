package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203123 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,3,2,1,1,0,0 for x=0,1,2,3,4,5,6.
 * 4,3,2,1,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203123 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203123() {
    super(4, 3, 2, 1, 1, 0, 0);
  }
}
