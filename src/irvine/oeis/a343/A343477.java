package irvine.oeis.a343;

import irvine.oeis.transform.PrimorialDigitWords;

/**
 * A343477 Numbers k whose representations in primorial base include each of the digits from 0 to d-1 exactly once, where d is the number of digits of k in primorial base.
 * @author Gregory Morse
 */
public class A343477 extends PrimorialDigitWords {

  /** Construct the sequence. */
  public A343477() {
    super(1, true, false, true, (k, max) -> max, d -> true);
  }
}
