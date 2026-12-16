package irvine.oeis.a102;

import irvine.oeis.base.TrueAlreadySequence;

/**
 * A102823 "True already", base 10, start 0: a(n) is the least integer such that the sequence up to a(n-1) written in base 10 contains floor(a(n)/10) copies of the digit a(n) % 10, with a(0) = 0.
 * @author Gregory Morse
 */
public class A102823 extends TrueAlreadySequence {

  /** Construct the sequence. */
  public A102823() {
    super(10);
  }
}
