package irvine.oeis.a308;

import irvine.oeis.InverseSequence;

/**
 * A308541 Inverse permutation to A308539.
 * @author Gregory Morse
 */
public class A308541 extends InverseSequence {

  /** Construct the sequence. */
  public A308541() {
    super(1, 1, new A308539());
  }
}
