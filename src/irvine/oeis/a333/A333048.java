package irvine.oeis.a333;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333048 Number of compositions of n^2 into powers of n.
 * @author Gregory Morse
 */
public class A333048 extends LambdaSequence {

  /** Construct the sequence. */
  public A333048() {
    super(0, n -> n < 2 ? Z.ONE : Integers.SINGLETON.sum(0, n, k -> Binomial.binomial(n * n - (n - 1) * k, k)).add(1));
  }
}
