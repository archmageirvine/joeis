package irvine.oeis.a351;

import irvine.oeis.SisyphusSequence;

/**
 * A351102 Variation of the Sisyphus sequence A350877: the same rules apply except that each time a(n) is divided by a prime the dividing prime is incremented to the next prime.
 * a prime the dividing prime is incremented to the next prime.
 * @author Gregory Morse
 */
public class A351102 extends SisyphusSequence {

  /** Construct the sequence. */
  public A351102() {
    super(true, false);
  }
}
