package irvine.oeis.a130;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A130572 Inverse permutation to A130571.
 * @author Gregory Morse
 */
public class A130572 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A130572() {
    super(0, new A130571());
  }
}
