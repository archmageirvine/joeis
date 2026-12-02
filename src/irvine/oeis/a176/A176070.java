package irvine.oeis.a176;

import irvine.oeis.a070.A070689;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A176070 Numbers of the form k^3+k^2+k+1 that are the product of two distinct primes.
 * @author Gregory Morse
 */
public class A176070 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A176070() {
    super(1, new A070689().skip(1), v -> v.add(1).multiply(v.square().add(1)));
  }
}
