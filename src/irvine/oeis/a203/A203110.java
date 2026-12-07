package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203110 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,4,0,0,2,2,0 for x=0,1,2,3,4,5,6.
 * 1,4,0,0,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203110 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203110() {
    super(1, 4, 0, 0, 2, 2, 0);
  }
}
