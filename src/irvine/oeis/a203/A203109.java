package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203109 Number of n X n X n 0..6 triangular arrays with each element x equal to the number of its neighbors equal to 6,6,2,0,2,2,1 for x=0,1,2,3,4,5,6.
 * to 6,6,2,0,2,2,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203109 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203109() {
    super(6, 6, 2, 0, 2, 2, 1);
  }
}
