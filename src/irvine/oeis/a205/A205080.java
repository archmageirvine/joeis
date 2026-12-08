package irvine.oeis.a205;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A205080 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,0,0,0,0,1,0 for x=0,1,2,3,4,5,6.
 * 5,0,0,0,0,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A205080 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A205080() {
    super(true, 5, 0, 0, 0, 0, 1, 0);
  }
}
