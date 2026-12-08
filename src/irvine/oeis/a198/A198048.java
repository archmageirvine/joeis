package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198048 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,0,0,2,1,0 for x=0,1,2,3,4,5,6.
 * 5,0,0,0,2,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198048 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198048() {
    super(5, 0, 0, 0, 2, 1, 0);
  }
}
