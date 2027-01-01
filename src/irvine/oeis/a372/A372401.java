package irvine.oeis.a372;

import irvine.oeis.transform.SmoothPowerRankSequence;

/**
 * A372401 Position of 210^n among 7-smooth numbers A002473.
 * @author Gregory Morse
 */
public class A372401 extends SmoothPowerRankSequence {

  /** Construct the sequence. */
  public A372401() {
    super(210, 2, 3, 5, 7);
  }
}
