package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203379 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,4,0,2,1,0,0 for x=0,1,2,3,4,5,6.
 * 3,4,0,2,1,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203379 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203379() {
    super(3, 4, 0, 2, 1, 0, 0);
  }
}
