package irvine.oeis.a380;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A380538 Numbers k such that k is not a multiple of A351566(k), where A351566 is the radix prime of the second least significant nonzero digit in the primorial base expansion of n, or 1 if there is no such digit.
 * @author Gregory Morse
 */
public class A380538 extends FilterSequence {

  /** Construct the sequence. */
  public A380538() {
    super(1, new A000027(), n -> !A380537.matches(n));
  }
}
