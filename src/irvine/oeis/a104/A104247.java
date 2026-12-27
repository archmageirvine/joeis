package irvine.oeis.a104;

import irvine.oeis.FilterSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a007.A007605;

/**
 * A104247 Primes that are the sum of digits of the first k primes for some k.
 * @author Gregory Morse
 */
public class A104247 extends FilterSequence {

  /** Construct the sequence. */
  public A104247() {
    super(1, new PartialSumSequence(new A007605()), t -> t.isProbablePrime());
  }
}
