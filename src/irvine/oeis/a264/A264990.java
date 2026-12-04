package irvine.oeis.a264;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A264990 a(n) = number of occurrences of a most frequent nonzero digit in factorial base representation (A007623) of n.
 * of n.
 * @author Gregory Morse
 */
public class A264990 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A264990() {
    super(0, new A001477(), FactorialBaseDigits::maxMultiplicity);
  }
}
