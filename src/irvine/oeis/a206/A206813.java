package irvine.oeis.a206;

import irvine.oeis.transform.PowerRankSequence;

/**
 * A206813 Position of 3^n in joint ranking of {2^i}, {3^j}, {5^k}.
 * @author Gregory Morse
 */
public class A206813 extends PowerRankSequence {

  /** Construct the sequence. */
  public A206813() {
    super(1, 0, 0, 3, 2, 5);
  }
}
