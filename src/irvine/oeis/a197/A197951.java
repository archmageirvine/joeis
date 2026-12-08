package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197951 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,5,3,0,0,1,0 for x=0,1,2,3,4,5,6.
 * 5,5,3,0,0,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197951 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197951() {
    super(true, 5, 5, 3, 0, 0, 1, 0);
  }
}
