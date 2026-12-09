package irvine.oeis.a350;

import irvine.oeis.SisyphusSequence;

/**
 * A350877 The Sisyphus sequence: start the sequence S with a(1) = 1 and extend S with a(n)/2 when a(n) is even, otherwise with a(n) + the smallest prime not yet added.
 * otherwise with a(n) + the smallest prime not yet added.
 * @author Gregory Morse
 */
public class A350877 extends SisyphusSequence {

  /** Construct the sequence. */
  public A350877() {
    super(false, false);
  }
}
