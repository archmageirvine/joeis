package irvine.oeis.a372;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.DirectSequence;
import irvine.oeis.a053.A053871;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A372260 Triangle read by rows: T(n, k) = (T(n-1, k-1) + T(n-1, k)) * 2 * n with initial values T(n, 0) = Sum_{i=0..n} (-1)^(n-i) * binomial(n, i) * A001147(i) and T(i, j) = 0 if j &gt; i.
 * @author Gregory Morse
 */
public class A372260 extends LambdaTriangle {

  private A372260(final DirectSequence column) {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, k, i -> Binomial.binomial(k, i).multiply(column.a(n - i)))
      .shiftLeft(2L * k).multiply(Binomial.binomial(n, k)).divide(Binomial.binomial(2L * k, k)));
  }

  /** Construct the sequence. */
  public A372260() {
    this(DirectSequence.create(new A053871()));
  }
}
