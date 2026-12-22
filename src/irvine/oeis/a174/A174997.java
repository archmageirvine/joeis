package irvine.oeis.a174;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000045;

/**
 * A174997 Integer part of the greatest eigenvalues of the matrix n X n whose elements are the Fibonacci numbers F(n) (A000045) such that n X n = ((F(0),F(1),...,F(n-1)),(F(n),F(n+1),...,F(2n-1)),...,(F(n(n-1)),F(n(n-1)+1),...,F(n^2-1))), for n=1,2,...
 * @author Gregory Morse
 */
public class A174997 extends LambdaSequence {

  /** Construct the sequence. */
  public A174997() {
    this(DirectSequence.forceCreate(0, new A000045()));
  }

  private A174997(final DirectSequence a000045) {
    super(1, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(), i -> a000045.a(Z.valueOf(n)
        .multiply(i).add(i))));
  }
}
