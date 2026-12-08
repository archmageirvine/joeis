package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198056 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 0,5,0,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 0,5,0,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198056 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198056() {
    super(true, 0, 5, 0, 1, 1, 1, 1);
  }
}
