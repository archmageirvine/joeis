package irvine.oeis.a195;

import irvine.oeis.a085.A085787;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195827 Triangle read by rows with T(n,k) = n - A085787(k), n&gt;=1, k&gt;=1, if (n - A085787(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195827 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195827() {
    super(1, new A085787().skip(1));
  }
}
