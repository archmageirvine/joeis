package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198160 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,3,3,1,1,0,1 for x=0,1,2,3,4,5,6.
 * 2,3,3,1,1,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198160 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198160() {
    super(2, 3, 3, 1, 1, 0, 1);
  }
}
