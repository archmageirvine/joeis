package irvine.oeis.a195;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A195157 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,3,2,0,1,0,2 for x=0,1,2,3,4,5,6.
 * 4,3,2,0,1,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A195157 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A195157() {
    super(4, 3, 2, 0, 1, 0, 2);
  }
}
