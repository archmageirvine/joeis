package irvine.oeis.a134;

import irvine.oeis.FilterSequence;

/**
 * A134642 Nonprime permutational numbers A134640.
 * @author Gregory Morse
 */
public class A134642 extends FilterSequence {

  /** Construct the sequence. */
  public A134642() {
    super(1, new A134640(), n -> !n.isProbablePrime());
  }
}
