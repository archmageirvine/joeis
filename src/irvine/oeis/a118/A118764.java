package irvine.oeis.a118;

import irvine.oeis.InverseSequence;

/**
 * A118764 Inverse of A118763.
 * @author Gregory Morse
 */
public class A118764 extends InverseSequence {

  /** Construct the sequence. */
  public A118764() {
    super(0, 0, new A118763());
  }
}
