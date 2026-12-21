package irvine.oeis.a377;

import irvine.oeis.base.DigitPairWalk;

/**
 * A377912 Numbers such that every even digit except the last is immediately followed by a strictly larger digit.
 * @author Gregory Morse
 */
public class A377912 extends DigitPairWalk {

  /** Construct the sequence. */
  public A377912() {
    super(1, true, (a, b) -> (a & 1) != 0 || a < b);
  }
}
