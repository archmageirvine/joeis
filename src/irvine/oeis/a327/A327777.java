package irvine.oeis.a327;

import irvine.oeis.FilterSequence;

/**
 * A327777 Prime numbers whose binary indices have integer mean and integer geometric mean.
 * @author Gregory Morse
 */
public class A327777 extends FilterSequence {

  /** Construct the sequence. */
  public A327777() {
    super(1, new A327368(), PRIME);
  }
}
