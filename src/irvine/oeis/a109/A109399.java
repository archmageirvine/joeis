package irvine.oeis.a109;

import java.util.Arrays;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A109399 Numbers with at least two 3s in their prime signature.
 * @author Gregory Morse
 */
public class A109399 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A109399() {
    super(e -> Arrays.stream(e).filter(x -> x == 3).count() >= 2);
  }
}
