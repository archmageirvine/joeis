package irvine.oeis.a340;

import irvine.oeis.a091.A091050;
import irvine.oeis.a125.A125134;

/**
 * A340795 a(n) is the number of divisors of n that are Brazilian.
 * @author Gregory Morse
 */
public class A340795 extends A091050 {

  /** Construct the sequence. */
  public A340795() {
    super(new A125134(), true, false);
  }
}
