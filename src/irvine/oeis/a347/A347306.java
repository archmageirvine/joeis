package irvine.oeis.a347;

import irvine.oeis.InverseSequence;

/**
 * A347306 When k appears in A347113, or -1 if k never appears.
 * @author Gregory Morse
 */
public class A347306 extends InverseSequence {

  /** Construct the sequence. */
  public A347306() {
    super(1, new A347113());
  }
}
