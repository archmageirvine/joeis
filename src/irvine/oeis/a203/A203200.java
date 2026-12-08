package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203200 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,0,0,1,0,0 for x = 0,1,2,3,4,5,6.
 * 4,0,0,0,1,0,0 for x = 0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203200 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203200() {
    super(4, 0, 0, 0, 1, 0, 0);
  }
}
