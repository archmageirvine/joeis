package irvine.oeis.a371;

import irvine.oeis.EqualBlockSums;
import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A371782 Numbers with non-biquanimous prime signature.
 * @author Gregory Morse
 */
public class A371782 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A371782() {
    super(p -> p.length != 0 && !EqualBlockSums.split(p, 2));
  }
}
