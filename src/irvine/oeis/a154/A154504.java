package irvine.oeis.a154;

import irvine.oeis.FilterSequence;

/**
 * A154504 Prime numbers of A154503.
 * @author Gregory Morse
 */
public class A154504 extends FilterSequence {

  /** Construct the sequence. */
  public A154504() {
    super(1, new A154503(), n -> n.isProbablePrime());
  }
}
