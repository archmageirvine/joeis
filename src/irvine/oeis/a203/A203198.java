package irvine.oeis.a203;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A203198 Number of n X n X n 0..6 triangular arrays with each element x equal to the number its neighbors equal to 6,0,2,0,0,0,1 for x=0,1,2,3,4,5,6.
 * 6,0,2,0,0,0,1 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A203198 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A203198() {
    super(6, 0, 2, 0, 0, 0, 1);
  }
}
