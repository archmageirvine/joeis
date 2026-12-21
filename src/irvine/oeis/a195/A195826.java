package irvine.oeis.a195;

import irvine.oeis.a000.A000217;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195826 Triangle read by rows with T(n,k) = n - A000217(k), n&gt;=1, k&gt;=1, if (n - A000217(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195826 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195826() {
    super(1, new A000217().skip(1));
  }
}
