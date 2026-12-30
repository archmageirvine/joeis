package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277196 Permutation of natural numbers: a(n) = A107079(A277006(n)).
 * @author Gregory Morse
 */
public class A277196 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277196() {
    super(0, new A277006(), (n, v) -> Integers.SINGLETON.sum(1, v.sqrt().longValueExact(), k -> v.divide(k * k).multiply(Functions.MOBIUS.l(k))));
  }
}
