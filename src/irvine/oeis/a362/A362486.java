package irvine.oeis.a362;

import irvine.oeis.FilterPositionSequence;

/**
 * A362486 Infinitary nontotient numbers: values not in the range of the infinitary totient function iphi (A091732).
 * @author Gregory Morse
 */
public class A362486 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A362486() {
    super(1, 1, new A362485(), 0);
  }
}
