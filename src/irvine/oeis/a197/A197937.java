package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197937 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 4,4,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * 4,4,2,0,2,0,2 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197937 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197937() {
    super(4, 4, 2, 0, 2, 0, 2);
  }
}
