package irvine.oeis.a196;

import irvine.oeis.RationalPythagoreanTripleSequence;

/**
 * A196261 Positive integers c in (1/4)-Pythagorean triples (a,b,c) satisfying a&lt;=b, in order of increasing a and then increasing b.
 * @author Gregory Morse
 */
public class A196261 extends RationalPythagoreanTripleSequence {

  /** Construct the sequence. */
  public A196261() {
    super(2, 1, 4, false);
  }
}
