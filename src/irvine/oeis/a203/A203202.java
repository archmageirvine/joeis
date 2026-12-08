package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203202 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,3,0,1,0,1,0 for x=0,1,2,3,4,5,6.
 * 5,3,0,1,0,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203202 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203202() {
    super(5, 3, 0, 1, 0, 1, 0);
  }
}
