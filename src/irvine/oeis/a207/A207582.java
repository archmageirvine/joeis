package irvine.oeis.a207;

import irvine.oeis.ShiftedTripleGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A207582 T(n,k)=Number of nXk 0..3 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207582 extends LambdaArray {

  /** Construct the sequence. */
  public A207582() {
    super(1, 1, 1, -1, new ShiftedTripleGrid(4, true)::rectangle);
  }
}
