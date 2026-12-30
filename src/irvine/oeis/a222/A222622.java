package irvine.oeis.a222;

import irvine.oeis.a113.A113966;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A222622 Inverse permutation to A113966.
 * @author Gregory Morse
 */
public class A222622 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A222622() {
    super(1, new A113966());
  }
}
