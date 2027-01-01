package irvine.oeis.a362;

import java.util.Arrays;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A362841 Numbers with at least one 5 in their prime signature.
 * @author Gregory Morse
 */
public class A362841 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A362841() {
    super(e -> Arrays.stream(e).anyMatch(x -> x == 5));
  }
}
