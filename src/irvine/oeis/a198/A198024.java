package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198024 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,6,1,0,1,0,1 for x=0,1,2,3,4,5,6.
 * 4,6,1,0,1,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198024 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198024() {
    super(4, 6, 1, 0, 1, 0, 1);
  }
}
