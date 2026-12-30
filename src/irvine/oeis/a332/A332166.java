package irvine.oeis.a332;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A332166 Inverse permutation to A332144.
 * @author Gregory Morse
 */
public class A332166 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A332166() {
    super(0, new A332144());
  }
}
