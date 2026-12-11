package irvine.oeis.a196;

import irvine.oeis.RationalPythagoreanTripleSequence;

/**
 * A196262 Positive integers a in primitive (1/4)-Pythagorean triples (a,b,c) satisfying a&lt;=b, in order of increasing a and then increasing b.
 * @author Gregory Morse
 */
public class A196262 extends RationalPythagoreanTripleSequence {

  /** Construct the sequence. */
  public A196262() {
    super(0, 1, 4, true);
  }
}
