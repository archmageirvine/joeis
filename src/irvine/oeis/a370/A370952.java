package irvine.oeis.a370;

import irvine.oeis.a125.A125717;

/**
 * A370952 a(1) = 1; for n &gt; 1, a(n) is the least positive integer not already in the sequence such that a(n) == a(n-1) (mod 2*n-1).
 * @author Gregory Morse
 */
public class A370952 extends A125717 {

  /** Construct the sequence. */
  public A370952() {
    super(1, n -> 2 * n - 1);
  }
}
