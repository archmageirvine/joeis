package irvine.oeis.a134;

import irvine.oeis.FilterSequence;

/**
 * A134643 Odd permutational numbers A134640.
 * @author Gregory Morse
 */
public class A134643 extends FilterSequence {

  /** Construct the sequence. */
  public A134643() {
    super(1, new A134640(), n -> n.isOdd());
  }
}
