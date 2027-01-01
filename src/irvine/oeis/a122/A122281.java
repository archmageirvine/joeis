package irvine.oeis.a122;

import irvine.oeis.InverseSequence;

/**
 * A122281 Inverse permutation to sequence A122280.
 * @author Gregory Morse
 */
public class A122281 extends InverseSequence {

  /** Construct the sequence. */
  public A122281() {
    super(1, 1, new A122280());
  }
}
