package irvine.oeis.a328;

import irvine.oeis.base.ZeckendorfWeightSequence;

/**
 * A328847 Number of terms in Zeckendorf expansion needed to write the first Fibonacci based variant of arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A328847 extends ZeckendorfWeightSequence {

  /** Construct the sequence. */
  public A328847() {
    super(new A328845());
  }
}
