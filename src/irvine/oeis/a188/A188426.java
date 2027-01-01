package irvine.oeis.a188;

import irvine.oeis.transform.SmoothPowerRankSequence;

/**
 * A188426 Position of 3^n in A051037 (5-smooth numbers).
 * @author Gregory Morse
 */
public class A188426 extends SmoothPowerRankSequence {

  /** Construct the sequence. */
  public A188426() {
    super(3, 2, 3, 5);
  }
}
