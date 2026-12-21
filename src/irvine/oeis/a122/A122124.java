package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A122124 Numbers n such that 25 divides Sum[ Prime[k]^n, {k,1,n}].
 * @author Gregory Morse
 */
public class A122124 extends FilterSequence {

  /** Construct the sequence. */
  public A122124() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Integers.SINGLETON.sum(1, 25, k -> Functions.PRIME.z(k).pow(n)), 25).isInteger());
  }
}
