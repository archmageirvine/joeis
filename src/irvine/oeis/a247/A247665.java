package irvine.oeis.a247;

import irvine.oeis.a090.A090252;

/**
 * A247665 a(1)=2; thereafter a(n) is the smallest number &gt;= 2 not yet used which is compatible with the condition that a(n) is relatively prime to the next n terms.
 * condition that a(n) is relatively prime to the next n terms.
 * @author Gregory Morse
 */
public class A247665 extends A090252 {

  /** Construct the sequence. */
  public A247665() {
    super(2, false);
  }
}
