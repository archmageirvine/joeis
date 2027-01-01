package irvine.oeis.a176;

import java.util.Arrays;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A176297 Numbers with at least one 3 in their prime signature.
 * @author Gregory Morse
 */
public class A176297 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A176297() {
    super(e -> Arrays.stream(e).anyMatch(x -> x == 3));
  }
}
