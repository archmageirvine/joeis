package irvine.oeis.a276;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A276005 Numbers with hit-free factorial base representations; positions of zeros in A276004 &amp; A276007.
 * @author Gregory Morse
 */
public class A276005 extends FilterSequence {

  /** Construct the sequence. */
  public A276005() {
    super(0, new A001477(), n -> FactorialDigitArithmetic.slopes(n)[3] == 0);
  }
}
