package irvine.oeis.a102;

import irvine.oeis.base.TrueAlreadySequence;

/**
 * A102826 "True already", base 4, start 0: a(n) is the least integer such that the sequence up to a(n-1) written in base 4 contains floor(a(n)/4) copies of the digit a(n) % 4, with a(0) = 0.
 * @author Gregory Morse
 */
public class A102826 extends TrueAlreadySequence {

  /** Construct the sequence. */
  public A102826() {
    super(4);
  }
}
