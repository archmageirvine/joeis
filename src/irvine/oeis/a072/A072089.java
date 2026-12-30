package irvine.oeis.a072;

import irvine.oeis.InverseSequence;

/**
 * A072089 Permutation of natural numbers induced by the automorphism gt-df-&gt;bf (switch from the Depth First to the Breadth First coding for the general trees/parenthesizations) acting on the parenthesizations encoded by A014486.
 * @author Gregory Morse
 */
public class A072089 extends InverseSequence {

  /** Construct the sequence. */
  public A072089() {
    super(0, 0, new A072088(), 0);
  }
}
