package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197741 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,1,2,2,1,2,0 for x=0,1,2,3,4,5,6.
 * 5,1,2,2,1,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197741 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197741() {
    super(true, 5, 1, 2, 2, 1, 2, 0);
  }
}
