package irvine.oeis.a195;

import irvine.oeis.a118.A118277;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195829 Triangle read by rows with T(n,k) = n - A118277(k), n&gt;=1, k&gt;=1, if (n - A118277(k))&gt;=0.
 * @author Gregory Morse
 */
public class A195829 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195829() {
    super(1, new A118277().skip(1));
  }
}
