package irvine.oeis.a371;

import irvine.oeis.EqualBlockSums;
import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A371781 Numbers with biquanimous prime signature.
 * @author Gregory Morse
 */
public class A371781 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A371781() {
    super(p -> p.length == 0 || EqualBlockSums.split(p, 2));
  }
}
