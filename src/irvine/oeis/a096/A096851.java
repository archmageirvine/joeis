package irvine.oeis.a096;

import irvine.oeis.FilterSequence;

/**
 * A096851 Even transient values of f(x)=phi(sigma(x)) iterations.
 * @author Gregory Morse
 */
public class A096851 extends FilterSequence {

  /** Construct the sequence. */
  public A096851() {
    super(1, new A096849(), EVEN);
  }
}
