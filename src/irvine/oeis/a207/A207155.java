package irvine.oeis.a207;

import irvine.oeis.TriangularNeighborColorCountSequence;

/**
 * A207155 Number of nXnXn 0..6 triangular arrays with each element x equal to the number its neighbors equal to 5,5,2,0,0,1,0 for x=0,1,2,3,4,5,6.
 * 5,5,2,0,0,1,0 for x=0,1,2,3,4,5,6.
 * @author Gregory Morse
 */
public class A207155 extends TriangularNeighborColorCountSequence {

  /** Construct the sequence. */
  public A207155() {
    super(5, 5, 2, 0, 0, 1, 0);
  }
}
