package irvine.oeis.a304;

import irvine.oeis.InverseSequence;
import irvine.oeis.a280.A280866;

/**
 * A304741 Inverse permutation to A280866.
 * @author Gregory Morse
 */
public class A304741 extends InverseSequence {

  /** Construct the sequence. */
  public A304741() {
    super(1, 1, new A280866());
  }
}
