package irvine.oeis.a356;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A356751 Positive integers m such that x^2 - x + m contains more than m/2 prime numbers for x = 1, 2, ..., m.
 * @author Gregory Morse
 */
public class A356751 extends FilterSequence {

  /** Construct the sequence. */
  public A356751() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Integers.SINGLETON.sum(1, n.longValueExact(), i -> Z.valueOf(i).square().subtract(i)
        .add(n).isProbablePrime() ? Z.ONE : Z.ZERO).multiply(2).compareTo(n) > 0);
  }
}
