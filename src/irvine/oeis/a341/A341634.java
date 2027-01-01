package irvine.oeis.a341;

import irvine.oeis.a002.A002473;
import irvine.oeis.a107.A107698;

/**
 * A341634 Smallest prime whose product of digits (A007954) is the n-th 7-smooth number = A002473(n), with a(0) = 101.
 * @author Gregory Morse
 */
public class A341634 extends A107698 {

  /** Construct the sequence. */
  public A341634() {
    super(0, new A002473().prepend(0));
  }
}
