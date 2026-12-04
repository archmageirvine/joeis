package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197797 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,0,2,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 6,0,2,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197797 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197797() {
    super(6, 0, 2, 1, 1, 1, 1);
  }
}
