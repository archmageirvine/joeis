package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203212 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,2,0,2,2,2,0 for x=0,1,2,3,4,5,6.
 * 3,2,0,2,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203212 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203212() {
    super(3, 2, 0, 2, 2, 2, 0);
  }
}
