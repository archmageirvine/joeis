package irvine.oeis.a160;

import irvine.oeis.a100.A100893;

/**
 * A160751 a(n) is the smallest n-digit prime formed by appending a digit to a(n-1); a(1)=6.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A160751 extends A100893 {

  /** Construct the sequence. */
  public A160751() {
    super(1, 6, false);
  }
}
