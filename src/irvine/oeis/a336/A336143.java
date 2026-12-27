package irvine.oeis.a336;

import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;
import irvine.oeis.a125.A125134;

/**
 * A336143 Integers that are Brazilian and not Colombian.
 * @author Gregory Morse
 */
public class A336143 extends FilterSequence {

  /** Construct the sequence. */
  public A336143() {
    super(1, new A125134(), t -> A096234.generator(t.longValueExact()) >= 0);
  }
}
