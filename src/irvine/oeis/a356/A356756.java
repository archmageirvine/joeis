package irvine.oeis.a356;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A356756 Positive integers m such that x^2 + x + m contains at least m/2 prime numbers for x = 1, 2, ..., m.
 * @author Gregory Morse
 */
public class A356756 extends FilterSequence {

  /** Construct the sequence. */
  public A356756() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Integers.SINGLETON.sum(1, n.longValueExact(), i -> Z.valueOf(i).pow(2).add(i)
        .add(n).isProbablePrime() ? Z.valueOf(1) : Z.valueOf(0)).multiply(2).compareTo(n) >= 0);
  }
}
