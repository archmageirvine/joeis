package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197875 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 3,0,2,2,0,2,1 for x=0,1,2,3,4,5,6.
 * 3,0,2,2,0,2,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197875 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197875() {
    super(3, 0, 2, 2, 0, 2, 1);
  }
}
