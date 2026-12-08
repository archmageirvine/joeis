package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198157 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,2,0,0,2,0 for x=0,1,2,3,4,5,6.
 * 5,0,2,0,0,2,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198157 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198157() {
    super(5, 0, 2, 0, 0, 2, 0);
  }
}
