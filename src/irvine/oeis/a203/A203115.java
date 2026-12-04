package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203115 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,2,0,1,1,1 for x=0,1,2,3,4,5,6.
 * 4,0,2,0,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203115 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203115() {
    super(4, 0, 2, 0, 1, 1, 1);
  }
}
