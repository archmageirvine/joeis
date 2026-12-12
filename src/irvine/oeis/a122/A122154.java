package irvine.oeis.a122;

import irvine.oeis.a076.A076105;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A122154 Inverse permutation to A076105.
 * @author Gregory Morse
 */
public class A122154 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A122154() {
    super(1, new A076105());
  }
}
