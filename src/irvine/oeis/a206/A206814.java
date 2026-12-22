package irvine.oeis.a206;

import irvine.oeis.transform.PowerRankSequence;

/**
 * A206814 Position of 5^n in joint ranking of {2^i}, {3^j}, {5^k}.
 * @author Gregory Morse
 */
public class A206814 extends PowerRankSequence {

  /** Construct the sequence. */
  public A206814() {
    super(1, 0, 0, 5, 2, 3);
  }
}
