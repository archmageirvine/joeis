package irvine.oeis.a188;

import irvine.oeis.transform.SmoothPowerRankSequence;

/**
 * A188427 Position of 5^n in A051037 (5-smooth numbers).
 * @author Gregory Morse
 */
public class A188427 extends SmoothPowerRankSequence {

  /** Construct the sequence. */
  public A188427() {
    super(5, 2, 3, 5);
  }
}
