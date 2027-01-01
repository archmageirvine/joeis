package irvine.oeis.a338;

import irvine.oeis.FilterSequence;
import irvine.oeis.a158.A158923;

/**
 * A338396 The prime numbers in A158923.
 * @author Gregory Morse
 */
public class A338396 extends FilterSequence {

  /** Construct the sequence. */
  public A338396() {
    super(1, new A158923(), PRIME);
  }
}
