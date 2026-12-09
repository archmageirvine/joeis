package irvine.oeis.a302;

import irvine.oeis.a278.A278524;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A302046 A filter sequence analogous to A101296 for nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * (A083221).
 * @author Gregory Morse
 */
public class A302046 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A302046() {
    super(1, new A278524());
  }
}
