package irvine.oeis.a353;

import irvine.oeis.a352.A352808;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A353732 Inverse permutation to A352808: a(n) = index where n appears in A352808.
 * @author Gregory Morse
 */
public class A353732 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A353732() {
    super(0, new A352808());
  }
}
