package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197873 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,3,3,1,0,1,1 for x=0,1,2,3,4,5,6.
 * 5,3,3,1,0,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197873 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197873() {
    super(true, 5, 3, 3, 1, 0, 1, 1);
  }
}
