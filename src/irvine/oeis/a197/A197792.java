package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197792 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,2,0,2,2,0 for x=0,1,2,3,4,5,6.
 * 4,0,2,0,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197792 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197792() {
    super(4, 0, 2, 0, 2, 2, 0);
  }
}
