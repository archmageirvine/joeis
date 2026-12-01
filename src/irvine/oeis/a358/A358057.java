package irvine.oeis.a358;

import irvine.oeis.InverseSequence;
import irvine.oeis.a357.A357961;

/**
 * A358057 Inverse permutation to A357961.
 * @author Gregory Morse
 */
public class A358057 extends InverseSequence {

  /** Construct the sequence. */
  public A358057() {
    super(1, 1, new A357961());
  }
}
