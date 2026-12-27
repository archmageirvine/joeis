package irvine.oeis.a333;

import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;
import irvine.oeis.a125.A125134;

/**
 * A333858 Numbers that are both Colombian and Brazilian.
 * @author Gregory Morse
 */
public class A333858 extends FilterSequence {

  /** Construct the sequence. */
  public A333858() {
    super(1, new A125134(), t -> A096234.generator(t.longValueExact()) < 0);
  }
}
