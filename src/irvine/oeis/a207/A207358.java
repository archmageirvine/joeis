package irvine.oeis.a207;

import irvine.oeis.ShiftedTripleGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A207358 T(n,k)=Number of nXk 0..2 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207358 extends LambdaArray {

  /** Construct the sequence. */
  public A207358() {
    super(1, 1, 1, -1, new ShiftedTripleGrid(3, true)::rectangle);
  }
}
