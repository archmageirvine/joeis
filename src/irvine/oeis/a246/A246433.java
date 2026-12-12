package irvine.oeis.a246;

import irvine.oeis.InverseSequence;
import irvine.oeis.a113.A113963;

/**
 * A246433 Inverse permutation to A113963.
 * @author Gregory Morse
 */
public class A246433 extends InverseSequence {

  /** Construct the sequence. */
  public A246433() {
    super(1, 1, new A113963());
  }
}
