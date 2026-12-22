package irvine.oeis.a195;

import irvine.oeis.a001.A001082;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195828 Triangle read by rows with T(n,k) = n - A001082(k+1), n&gt;=1, k&gt;=1, if (n - A001082(k+1))&gt;=0.
 * @author Gregory Morse
 */
public class A195828 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195828() {
    super(1, new A001082().skip(1));
  }
}
