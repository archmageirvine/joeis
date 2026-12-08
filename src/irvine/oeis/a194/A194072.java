package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194072 Inverse permutation to A194071; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194072 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194072() {
    super(1, new A194069(), Mode.INVERSE);
  }
}
