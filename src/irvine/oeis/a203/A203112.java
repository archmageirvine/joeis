package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203112 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,1,2,0,0,0,2 for x=0,1,2,3,4,5,6.
 * 6,1,2,0,0,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203112 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203112() {
    super(6, 1, 2, 0, 0, 0, 2);
  }
}
