package irvine.oeis.a353;

import irvine.oeis.a352.A352633;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A353604 Inverse permutation to A352633.
 * @author Gregory Morse
 */
public class A353604 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A353604() {
    super(1, new A352633());
  }
}
