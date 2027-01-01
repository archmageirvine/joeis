package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001358;

/**
 * A133608 Numbers n such that the sum of digits of n-th semiprime equals sum of digits of n.
 * @author Gregory Morse
 */
public class A133608 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A133608() {
    super(1, 1, new A001358(), (k, n) -> Functions.DIGIT_SUM.i(n) == Functions.DIGIT_SUM.i(k));
  }
}
