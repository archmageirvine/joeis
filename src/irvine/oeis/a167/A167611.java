package irvine.oeis.a167;

import irvine.oeis.FilterSequence;
import irvine.oeis.a141.A141468;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A167611 Nonprimes that are the sum of two consecutive nonprimes.
 * @author Gregory Morse
 */
public class A167611 extends FilterSequence {

  /** Construct the sequence. */
  public A167611() {
    super(1, new FixedWindowSums(new A141468(), 2), k -> !k.isProbablePrime());
  }
}
