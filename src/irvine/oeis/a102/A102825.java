package irvine.oeis.a102;

import irvine.oeis.base.TrueAlreadySequence;

/**
 * A102825 "True already", base 3, start 0: a(n) is the least integer such that the sequence up to a(n-1) written in base 3 contains floor(a(n)/3) copies of the digit a(n) % 3, with a(0) = 0.
 * @author Gregory Morse
 */
public class A102825 extends TrueAlreadySequence {

  /** Construct the sequence. */
  public A102825() {
    super(3);
  }
}
