package irvine.oeis.a134;

import irvine.oeis.FilterSequence;

/**
 * A134644 Even permutational numbers A134640.
 * @author Gregory Morse
 */
public class A134644 extends FilterSequence {

  /** Construct the sequence. */
  public A134644() {
    super(1, new A134640(), n -> n.isEven());
  }
}
