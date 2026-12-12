package irvine.oeis.a358;

import irvine.oeis.a076.A076034;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A358874 Inverse permutation to A076034.
 * @author Gregory Morse
 */
public class A358874 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A358874() {
    super(1, new A076034());
  }
}
