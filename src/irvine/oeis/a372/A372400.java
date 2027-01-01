package irvine.oeis.a372;

import irvine.oeis.transform.SmoothPowerRankSequence;

/**
 * A372400 Position of 30^n among 5-smooth numbers A051037.
 * @author Gregory Morse
 */
public class A372400 extends SmoothPowerRankSequence {

  /** Construct the sequence. */
  public A372400() {
    super(30, 2, 3, 5);
  }
}
