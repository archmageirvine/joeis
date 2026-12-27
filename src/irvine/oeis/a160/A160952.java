package irvine.oeis.a160;

import irvine.oeis.a100.A100893;

/**
 * A160952 a(n) = largest (n+1)-digit prime formed by appending a digit to a(n-1); a(0)=2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A160952 extends A100893 {

  /** Construct the sequence. */
  public A160952() {
    super(0, 2, true);
  }
}
