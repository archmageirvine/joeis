package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198040 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,5,1,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 5,5,1,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198040 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198040() {
    super(true, 5, 5, 1, 1, 1, 1, 1);
  }
}
