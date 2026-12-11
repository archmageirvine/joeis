package irvine.oeis.a196;

import irvine.oeis.RationalPythagoreanTripleSequence;

/**
 * A196264 Positive integers c in primitive (1/4)-Pythagorean triples (a,b,c) satisfying a&lt;=b, in order of increasing a and then increasing b.
 * @author Gregory Morse
 */
public class A196264 extends RationalPythagoreanTripleSequence {

  /** Construct the sequence. */
  public A196264() {
    super(2, 1, 4, true);
  }
}
