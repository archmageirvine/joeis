package irvine.oeis.a227;

import irvine.oeis.transform.FactorialBaseRestrictedDigitsSequence;

/**
 * A227157 Numbers k whose factorial base representation A007623(k) does not contain any nonleading zeros.
 * @author Gregory Morse
 */
public class A227157 extends FactorialBaseRestrictedDigitsSequence {

  /** Construct the sequence. */
  public A227157() {
    super(1, false, (digits, position) -> digits[position] != 0);
  }
}
