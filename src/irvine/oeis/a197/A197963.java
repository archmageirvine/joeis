package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197963 Number of n X n X n 0..6 triangular arrays with each element x equal to the number of its neighbors equal to 6,0,1,0,0,0,1 for x=0,1,2,3,4,5,6.
 * to 6,0,1,0,0,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197963 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197963() {
    super(6, 0, 1, 0, 0, 0, 1);
  }
}
