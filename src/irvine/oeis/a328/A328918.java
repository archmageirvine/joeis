package irvine.oeis.a328;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a287.A287317;

/**
 * A328918 a(n) is the number of ordered pairs of positive integers (x, y) with x + y = 10^n, where x and y each have exactly n-digits but with initial zero digits allowed, and as strings, x and y are permutations of each other.
 * @author Gregory Morse
 */
public class A328918 extends LambdaSequence {

  /** Construct the sequence. */
  public A328918() {
    this(DirectSequence.forceCreate(0, new A287317()));
  }

  private A328918(final DirectSequence a287317) {
    super(1, n ->
      Integers.SINGLETON.sum(0, new Q(Z.valueOf(n).subtract(1), 2).floor().longValueExact(),
        k -> a287317.a(Z.valueOf(k))));
  }
}
