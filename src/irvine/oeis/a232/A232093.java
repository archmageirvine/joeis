package irvine.oeis.a232;

import irvine.oeis.transform.SmoothPowerRankSequence;

/**
 * A232093 Position of 7^n among 7-smooth numbers (A002473).
 * @author Gregory Morse
 */
public class A232093 extends SmoothPowerRankSequence {

  /** Construct the sequence. */
  public A232093() {
    super(7, 2, 3, 5, 7);
  }
}
