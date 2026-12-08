package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197706 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,6,2,4,2,2,1 for x=0,1,2,3,4,5,6.
 * 3,6,2,4,2,2,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197706 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197706() {
    super(3, 6, 2, 4, 2, 2, 1);
  }
}
