package irvine.oeis.a213;

import irvine.oeis.a002.A002657;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A213446 Numerators of higher order Bernoulli numbers.
 * @author Gregory Morse
 */
public class A213446 extends AffineSubsequence {

  /** Construct the sequence. */
  public A213446() {
    super(0, new A002657(), 2, 0);
  }
}
