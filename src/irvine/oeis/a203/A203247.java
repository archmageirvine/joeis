package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203247 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,3,2,1,2,0,2 for x=0,1,2,3,4,5,6.
 * 6,3,2,1,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203247 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203247() {
    super(true, 6, 3, 2, 1, 2, 0, 2);
  }
}
