package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.oeis.a320.A320655;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359786 Dirichlet inverse of A322353, where A322353(n) is the number of factorizations of n into distinct semiprimes.
 * semiprimes.
 * @author Gregory Morse
 */
public class A359786 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359786() {
    super(1, new A320655(), (n, v) -> (Functions.BIG_OMEGA.i(n) & 2) == 0 ? v : v.negate());
  }
}
