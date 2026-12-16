package irvine.oeis.a107;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.BelgianNumbers;

/**
 * A107062 Union of set of Belgian-k numbers for k = 0..9 which begin with k.
 * @author Gregory Morse
 */
public class A107062 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A107062() {
    super(0, 0, n -> (BelgianNumbers.starts(n) & (1 << (n.toString().charAt(0) - '0'))) != 0);
  }
}
