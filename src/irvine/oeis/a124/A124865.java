package irvine.oeis.a124;

import irvine.oeis.PrimeSquareDifferences;

/**
 * A124865 Numbers of the form p^2 - q^2 with p &gt; q prime.
 * @author Gregory Morse
 */
public class A124865 extends PrimeSquareDifferences {

  /** Construct the sequence. */
  public A124865() {
    super(false, count -> count > 0 ? 1 : 0);
  }
}
