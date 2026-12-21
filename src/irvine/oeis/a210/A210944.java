package irvine.oeis.a210;

import irvine.oeis.a195.A195818;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A210944 Triangle read by rows with T(n,k) = n - A195818(k), n&gt;=1, k&gt;=1, if (n - A195818(k))&gt;=0.
 * @author Gregory Morse
 */
public class A210944 extends ShiftedColumns {

  /** Construct the sequence. */
  public A210944() {
    super(1, new A195818().skip(1));
  }
}
