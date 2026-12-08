package irvine.oeis.a207;

import irvine.oeis.ShiftedTripleGrid;
import irvine.oeis.triangle.LambdaArray;

/**
 * A207989 T(n,k)=Number of nXk 0..2 arrays avoiding the pattern z z+1 z horizontally and z z-1 z vertically.
 * @author Gregory Morse
 */
public class A207989 extends LambdaArray {

  /** Construct the sequence. */
  public A207989() {
    super(1, 1, 1, -1, new ShiftedTripleGrid(3, false)::rectangle);
  }
}
