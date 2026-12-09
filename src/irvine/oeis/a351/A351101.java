package irvine.oeis.a351;

import irvine.oeis.SisyphusSequence;

/**
 * A351101 Variation of the Sisyphus sequence A350877: the same rules apply except that each time a(n) is divided by a prime the dividing prime is incremented to the next prime while the prime being added to each term is reset to 2.
 * a prime the dividing prime is incremented to the next prime while the prime being added to each term is reset to
 * 2.
 * @author Gregory Morse
 */
public class A351101 extends SisyphusSequence {

  /** Construct the sequence. */
  public A351101() {
    super(true, true);
  }
}
