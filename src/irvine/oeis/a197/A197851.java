package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197851 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 2,2,1,0,0,0,0 for x=0,1,2,3,4,5,6.
 * 2,2,1,0,0,0,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197851 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197851() {
    super(true, 2, 2, 1, 0, 0, 0, 0);
  }
}
