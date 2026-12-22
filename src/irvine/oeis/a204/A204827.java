package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A204827 Deficient numbers with even sum of divisors.
 * @author Gregory Morse
 */
public class A204827 extends FilterSequence {

  /** Construct the sequence. */
  public A204827() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA.z(1, n).compareTo(n.multiply(2)) < 0) && Functions.SIGMA.z(1, n).isEven());
  }
}
