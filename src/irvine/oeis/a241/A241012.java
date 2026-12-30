package irvine.oeis.a241;

import irvine.oeis.InverseSequence;
import irvine.oeis.a109.A109465;

/**
 * A241012 Inverse permutation to A109465.
 * @author Gregory Morse
 */
public class A241012 extends InverseSequence {

  /** Construct the sequence. */
  public A241012() {
    super(1, new A109465());
  }
}
