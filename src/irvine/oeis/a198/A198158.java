package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198158 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,3,2,1,2,2,0 for x=0,1,2,3,4,5,6.
 * 4,3,2,1,2,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198158 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198158() {
    super(true, 4, 3, 2, 1, 2, 2, 0);
  }
}
