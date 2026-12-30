package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343655 Number of pairwise coprime sets of divisors of n, where a singleton is not considered pairwise coprime unless it is {1}.
 * @author Gregory Morse
 */
public class A343655 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343655() {
    super(1, new A343654(), (n, t) -> t.multiply2().subtract(Functions.SIGMA0.z(n)));
  }
}
