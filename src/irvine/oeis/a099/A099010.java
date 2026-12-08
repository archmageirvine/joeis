package irvine.oeis.a099;

import irvine.oeis.KaprekarCycleSequence;

/**
 * A099010 Consider the Kaprekar map n-&gt;K(n) defined in A151949. Sequence gives numbers belonging to cycles of length greater than 1.
 * length greater than 1.
 * @author Gregory Morse
 */
public class A099010 extends KaprekarCycleSequence {

  /** Construct the sequence. */
  public A099010() {
    super(10, -1, false, false);
  }
}
