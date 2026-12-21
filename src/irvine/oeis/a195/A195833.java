package irvine.oeis.a195;

import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195833 Triangle read by rows with T(n,k) = n - A195313(k), n&gt;=1, k&gt;=1, if (n - A195313(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195833 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195833() {
    super(1, new A195313().skip(1));
  }
}
