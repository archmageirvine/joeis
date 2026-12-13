package irvine.oeis.a286;

import irvine.oeis.FibonacciSymmetricSequence;

/**
 * A286710 Numbers n whose Zeckendorf representation is of the form ww, for w a nonempty block of digits.
 * @author Gregory Morse
 */
public class A286710 extends FibonacciSymmetricSequence {

  /** Construct the sequence. */
  public A286710() {
    super(Type.REPEATED_HALF, false, false);
  }
}
