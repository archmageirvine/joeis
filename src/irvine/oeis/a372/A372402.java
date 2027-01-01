package irvine.oeis.a372;

import irvine.oeis.transform.SmoothPowerRankSequence;

/**
 * A372402 Position of 2310^n among 11-smooth numbers A051038.
 * @author Gregory Morse
 */
public class A372402 extends SmoothPowerRankSequence {

  /** Construct the sequence. */
  public A372402() {
    super(2310, 2, 3, 5, 7, 11);
  }
}
