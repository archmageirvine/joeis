package irvine.oeis.a198;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A198023 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,0,0,2,2,0,0 for x=0,1,2,3,4,5,6.
 * 4,0,0,2,2,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A198023 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A198023() {
    super(4, 0, 0, 2, 2, 0, 0);
  }
}
