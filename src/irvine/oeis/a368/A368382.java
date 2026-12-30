package irvine.oeis.a368;

import irvine.oeis.a125.A125717;

/**
 * A368382 a(1) = 1; for n &gt; 1, a(n) is the least positive integer not already in the sequence such that a(n) == a(n-1) (mod A004280(n)).
 * @author Gregory Morse
 */
public class A368382 extends A125717 {

  /** Construct the sequence. */
  public A368382() {
    super(1, n -> n == 2 ? 2 : 2 * n - 3);
  }
}
