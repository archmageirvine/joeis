package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203221 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,1,3,1,0,0,0 for x=0,1,2,3,4,5,6.
 * 2,1,3,1,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203221 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203221() {
    super(2, 1, 3, 1, 0, 0, 0);
  }
}
