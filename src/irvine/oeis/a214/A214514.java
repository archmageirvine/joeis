package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.oeis.ThreeParameterFormSequence;

/**
 * A214514 Numbers of the form p^2 + q^2 + r^2, where p, q, and r are primes.
 * @author Sean A. Irvine
 */
public class A214514 extends ThreeParameterFormSequence {

  /** Construct the sequence. */
  public A214514() {
    super(1, 1, 1, 1, (i, j, k) -> i <= j && j <= k ? Functions.PRIME.z(i).square().add(Functions.PRIME.z(j).square()).add(Functions.PRIME.z(k).square()) : null);
  }
}
