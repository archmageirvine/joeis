package irvine.oeis.a330;

import irvine.oeis.a329.A329303;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A330091 Inverse permutation to A329303.
 * @author Gregory Morse
 */
public class A330091 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A330091() {
    super(0, new A329303());
  }
}
