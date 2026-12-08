package irvine.oeis.a197;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A197933 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 0,0,2,1,1,1,1 for x=0,1,2,3,4,5,6.
 * 0,0,2,1,1,1,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A197933 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A197933() {
    super(0, 0, 2, 1, 1, 1, 1);
  }
}
