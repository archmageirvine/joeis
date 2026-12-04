package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198092 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 1,3,2,2,0,0,2 for x=0,1,2,3,4,5,6.
 * 1,3,2,2,0,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198092 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198092() {
    super(1, 3, 2, 2, 0, 0, 2);
  }
}
