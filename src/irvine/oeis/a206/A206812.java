package irvine.oeis.a206;

import irvine.oeis.transform.PowerRankSequence;

/**
 * A206812 Position of 2^n in joint ranking of {2^i}, {3^j}, {5^k}.
 * @author Gregory Morse
 */
public class A206812 extends PowerRankSequence {

  /** Construct the sequence. */
  public A206812() {
    super(1, 0, 0, 2, 3, 5);
  }
}
