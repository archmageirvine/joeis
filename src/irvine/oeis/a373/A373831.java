package irvine.oeis.a373;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A373831 Numbers whose primorial base representation has alternating digit sum that is a multiple of 3.
 * @author Gregory Morse
 */
public class A373831 extends FilterSequence {

  /** Construct the sequence. */
  public A373831() {
    super(1, new A001477(), n -> PrimorialDigits.alternatingSum(n) % 3 == 0);
  }
}
