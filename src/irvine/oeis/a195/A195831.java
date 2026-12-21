package irvine.oeis.a195;

import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195831 Triangle read by rows with T(n,k) = n - A195160(k), n&gt;=1, k&gt;=1, if (n - A195160(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195831 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195831() {
    super(1, new A195160().skip(1));
  }
}
