package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.oeis.a322.A322353;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359785 Dirichlet inverse of A320655, where A320655(n) is the number of factorizations of n into semiprimes.
 * @author Gregory Morse
 */
public class A359785 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359785() {
    super(1, new A322353(), (n, v) -> (Functions.BIG_OMEGA.i(n) & 2) == 0 ? v : v.negate());
  }
}
