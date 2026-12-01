package irvine.oeis.a333;

import irvine.oeis.InverseSequence;

/**
 * A333693 Inverse permutation to A333692.
 * @author Gregory Morse
 */
public class A333693 extends InverseSequence {

  /** Construct the sequence. */
  public A333693() {
    super(0, 0, new A333692());
  }
}
