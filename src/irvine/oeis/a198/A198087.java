package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198087 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,5,4,0,0,1,0 for x=0,1,2,3,4,5,6.
 * 5,5,4,0,0,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198087 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198087() {
    super(true, 5, 5, 4, 0, 0, 1, 0);
  }
}
