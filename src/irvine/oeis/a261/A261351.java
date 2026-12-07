package irvine.oeis.a261;

import irvine.oeis.InverseSequence;
import irvine.oeis.a084.A084385;

/**
 * A261351 Inverse permutation to A084385.
 * @author Gregory Morse
 */
public class A261351 extends InverseSequence {

  /** Construct the sequence. */
  public A261351() {
    super(1, 1, new A084385());
  }
}
