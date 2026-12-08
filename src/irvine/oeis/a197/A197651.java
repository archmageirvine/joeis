package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197651 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,1,1,1,4,0,3 for x=0,1,2,3,4,5,6.
 * 5,1,1,1,4,0,3 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197651 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197651() {
    super(true, 5, 1, 1, 1, 4, 0, 3);
  }
}
