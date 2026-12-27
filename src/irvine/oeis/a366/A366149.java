package irvine.oeis.a366;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000566;

/**
 * A366149 Triangle read by rows. T(n, k) = A000566(n - k + 1) * T(n, k - 1) + T(n - 1, k) for 0 &lt; k &lt; n. T(n, 0) = 1 and T(n, n) = T(n, n - 1) if n &gt; 0.
 * @author Gregory Morse
 */
public class A366149 extends A366138 {

  /** Construct the sequence. */
  public A366149() {
    super(DirectSequence.create(new A000566()));
  }
}
