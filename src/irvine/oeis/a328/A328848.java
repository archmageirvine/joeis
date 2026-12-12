package irvine.oeis.a328;

import irvine.oeis.base.ZeckendorfWeightSequence;

/**
 * A328848 Number of terms in Zeckendorf expansion needed to write the second Fibonacci based variant of arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A328848 extends ZeckendorfWeightSequence {

  /** Construct the sequence. */
  public A328848() {
    super(new A328846());
  }
}
