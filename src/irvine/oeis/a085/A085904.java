package irvine.oeis.a085;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002473;

/**
 * A085904 Numbers k such that k, k+1 and k+2 are 7-smooth, i.e., all prime divisors &lt;= 7 (A002473).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085904 extends FiniteSequence {

  /** Construct the sequence. */
  public A085904() {
    super(1, FINITE, A085152.consecutive(4, new A002473(), 3));
  }
}
