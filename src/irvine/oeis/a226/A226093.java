package irvine.oeis.a226;

import irvine.oeis.InverseSequence;

/**
 * A226093 Inverse permutation to A226077.
 * @author Gregory Morse
 */
public class A226093 extends InverseSequence {

  /** Construct the sequence. */
  public A226093() {
    super(1, 1, new A226077());
  }
}
