package irvine.oeis.a277;

import irvine.oeis.base.DigitDifferenceSequence;

/**
 * A277846 The digits of the absolute difference |a(n+1)-a(n)| are a sub(multi)set of the digits of a(n): Lexicographically first sequence with this property and without negative or repeated terms.
 * @author Gregory Morse
 */
public class A277846 extends DigitDifferenceSequence {

  /** Construct the sequence. */
  public A277846() {
    super(Mode.MULTISET);
  }
}
