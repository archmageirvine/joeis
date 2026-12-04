package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198042 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,2,0,0,1,2 for x=0,1,2,3,4,5,6.
 * 5,0,2,0,0,1,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198042 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198042() {
    super(5, 0, 2, 0, 0, 1, 2);
  }
}
