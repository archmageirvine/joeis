package irvine.oeis.a172;

import irvine.oeis.FilterSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a005.A005384;

/**
 * A172037 Prime partial sums of Sophie Germain primes A005384.
 * @author Gregory Morse
 */
public class A172037 extends FilterSequence {

  /** Construct the sequence. */
  public A172037() {
    super(1, new PartialSumSequence(1, new A005384()), PRIME);
  }
}
