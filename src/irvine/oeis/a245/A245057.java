package irvine.oeis.a245;

import irvine.oeis.a249.A249129;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A245057 Inverse permutation to A249129.
 * @author Gregory Morse
 */
public class A245057 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A245057() {
    super(0, new A249129());
  }
}
