package irvine.oeis.a102;

import irvine.oeis.base.TrueAlreadySequence;

/**
 * A102824 "True already", base 2, start 0: a(n) is the least integer such that the sequence up to a(n-1) written in base 2 contains floor(a(n)/2) copies of the digit a(n) % 2, with a(0) = 0.
 * @author Gregory Morse
 */
public class A102824 extends TrueAlreadySequence {

  /** Construct the sequence. */
  public A102824() {
    super(2);
  }
}
