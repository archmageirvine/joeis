package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198049 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,5,2,2,0,2,0 for x=0,1,2,3,4,5,6.
 * 1,5,2,2,0,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198049 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198049() {
    super(1, 5, 2, 2, 0, 2, 0);
  }
}
