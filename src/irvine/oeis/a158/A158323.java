package irvine.oeis.a158;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001359;
import irvine.oeis.a196.A196564;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A158323 Numbers that are the greater of twin primes such that the number of odd digits of the lesser prime equals the number of prime digits of the greater prime.
 * @author Gregory Morse
 */
public class A158323 extends SimpleTransformSequence {

  private static final A196564 ODD_DIGITS = new A196564();

  /** Construct the sequence. */
  public A158323() {
    super(1, new FilterSequence(1, new A001359(), p -> ODD_DIGITS.a(p).compareTo(A158314.primeDigits(p.add(2))) == 0), p -> p.add(2));
  }
}
