package irvine.oeis.a265;

import irvine.oeis.a001.A001813;
import irvine.oeis.transform.FactorialBaseLeadingDigitSequence;

/**
 * A265894 a(n) = A099563(A001813(n)); the most significant digit in factorial base representation of (2n)! / n!.
 * @author Gregory Morse
 */
public class A265894 extends FactorialBaseLeadingDigitSequence {

  /** Construct the sequence. */
  public A265894() {
    super(0, new A001813());
  }
}
