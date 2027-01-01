package irvine.oeis.a249;

import irvine.oeis.FilterSequence;
import irvine.oeis.a250.A250251;

/**
 * A249730 Odd nonprime terms in A250251.
 * @author Gregory Morse
 */
public class A249730 extends FilterSequence {

  /** Construct the sequence. */
  public A249730() {
    super(1, new A250251(), n -> n.isOdd() && !n.isProbablePrime());
  }
}
