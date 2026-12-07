package irvine.oeis.a373;

import irvine.math.z.FactorialFractions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A373085 Numbers k such that the factorial base representation of 1/k without the leading zeros is palindromic.
 * @author Gregory Morse
 */
public class A373085 extends FilterSequence {

  /** Construct the sequence. */
  public A373085() {
    super(1, new A001477().skip(1), FactorialFractions::palindromicReciprocal);
  }
}
