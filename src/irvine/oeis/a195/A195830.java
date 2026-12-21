package irvine.oeis.a195;

import irvine.oeis.a074.A074377;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195830 Triangle read by rows with T(n,k) = n - A074377(k), n&gt;=1, k&gt;=1, if (n - A074377(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195830 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195830() {
    super(1, new A074377().skip(1));
  }
}
