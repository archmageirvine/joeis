package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198159 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,1,3,1,0,0,0 for x=0,1,2,3,4,5,6.
 * 3,1,3,1,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198159 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198159() {
    super(3, 1, 3, 1, 0, 0, 0);
  }
}
