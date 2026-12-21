package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.oeis.a373.A373957;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374247 The greatest number of runs possible in a permutation of the prime factors of n (A373957) minus the number of distinct such factors (A001221).
 * @author Gregory Morse
 */
public class A374247 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374247() {
    super(1, new A373957(), (n, t) -> t.subtract(Functions.OMEGA.z(n)));
  }
}
