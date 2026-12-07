package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197936 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,1,2,2,0,0,0 for x=0,1,2,3,4,5,6.
 * 3,1,2,2,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197936 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197936() {
    super(3, 1, 2, 2, 0, 0, 0);
  }
}
