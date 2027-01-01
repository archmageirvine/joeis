package irvine.oeis.a225;

import java.util.Arrays;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A225228 Numbers with prime signatures (1,1,1) or (2,2,1) or (3,2,2).
 * @author Gregory Morse
 */
public class A225228 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A225228() {
    super(e -> Arrays.equals(e, new int[] {1, 1, 1}) || Arrays.equals(e, new int[] {2, 2, 1}) || Arrays.equals(e, new int[] {3, 2, 2}));
  }
}
