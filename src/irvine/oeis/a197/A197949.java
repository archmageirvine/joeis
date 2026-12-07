package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197949 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,3,2,1,0,0,2 for x=0,1,2,3,4,5,6.
 * 3,3,2,1,0,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197949 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197949() {
    super(3, 3, 2, 1, 0, 0, 2);
  }
}
