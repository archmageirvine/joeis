package irvine.oeis.a157;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a196.A196564;

/**
 * A157139 Odd numbers n with equal number of odd digits in n and n-th prime.
 * @author Gregory Morse
 */
public class A157139 extends FilterPositionSequence {

  private static final A196564 ODD_DIGITS = new A196564();

  /** Construct the sequence. */
  public A157139() {
    super(1, 1, new A000040(), (n, p) -> (n & 1) != 0 && ODD_DIGITS.a(n).equals(ODD_DIGITS.a(p)));
  }
}
