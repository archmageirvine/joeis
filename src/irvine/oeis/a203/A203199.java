package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203199 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,3,2,1,0,0,0 for x=0,1,2,3,4,5,6.
 * 3,3,2,1,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203199 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203199() {
    super(true, 3, 3, 2, 1, 0, 0, 0);
  }
}
