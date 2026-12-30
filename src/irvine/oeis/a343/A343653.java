package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343653 Number of non-singleton pairwise coprime nonempty sets of divisors &gt; 1 of n.
 * @author Gregory Morse
 */
public class A343653 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343653() {
    super(1, new A343654(), (n, t) -> t.subtract(Functions.SIGMA0.z(n)));
  }
}
