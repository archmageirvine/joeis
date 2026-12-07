package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203225 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,0,2,1,2,1,1 for x=0,1,2,3,4,5,6.
 * 6,0,2,1,2,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203225 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203225() {
    super(6, 0, 2, 1, 2, 1, 1);
  }
}
