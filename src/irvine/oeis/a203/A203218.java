package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203218 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,3,0,1,1,0,1 for x=0,1,2,3,4,5,6.
 * 6,3,0,1,1,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203218 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203218() {
    super(6, 3, 0, 1, 1, 0, 1);
  }
}
