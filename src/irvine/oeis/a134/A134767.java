package irvine.oeis.a134;

import irvine.oeis.FilterPositionSequence;

/**
 * A134767 Indices where primes occur in variant of permutational numbers A134750.
 * @author Gregory Morse
 */
public class A134767 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A134767() {
    super(1, 1, new A134750(), n -> n.isProbablePrime());
  }
}
