package irvine.oeis.a276;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A276006 Numbers with at least one hit in their factorial base representations (see comments for the definition); positions of nonzeros in A276004 &amp; A276007.
 * @author Gregory Morse
 */
public class A276006 extends FilterSequence {

  /** Construct the sequence. */
  public A276006() {
    super(1, new A000027(), n -> FactorialDigitArithmetic.slopes(n)[3] != 0);
  }
}
