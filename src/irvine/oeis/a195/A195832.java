package irvine.oeis.a195;

import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195832 Triangle read by rows with T(n,k) = n - A195162(k), n&gt;=1, k&gt;=1, if (n - A195162(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195832 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195832() {
    super(1, new A195162().skip(1));
  }
}
