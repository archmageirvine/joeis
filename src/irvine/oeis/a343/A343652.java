package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005361;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343652 Number of maximal pairwise coprime sets of divisors of n.
 * @author Gregory Morse
 */
public class A343652 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343652() {
    super(1, new A005361(), (n, t) -> t.multiply(Functions.BELL.z(Functions.OMEGA.i(n))));
  }
}
