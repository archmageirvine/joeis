package irvine.oeis.a196;

import irvine.oeis.RationalPythagoreanTripleSequence;

/**
 * A196260 Positive integers b in (1/4)-Pythagorean triples (a,b,c) satisfying a&lt;=b, in order of increasing a and then increasing b.
 * @author Gregory Morse
 */
public class A196260 extends RationalPythagoreanTripleSequence {

  /** Construct the sequence. */
  public A196260() {
    super(1, 1, 4, false);
  }
}
