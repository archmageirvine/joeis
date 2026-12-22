package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a081.A081290;

/**
 * A244215 a(0)=0, and for n&gt;=1, if n is the k-th Catalan number (A000108(k)), a(n) = k, otherwise the difference of the indices of the two largest Catalan numbers whose sum is less than or equal to n: a(n) = A244160(n) - A244160(n-A081290(n)).
 * @author Gregory Morse
 */
public class A244215 extends LambdaSequence {

  /** Construct the sequence. */
  public A244215() {
    this(DirectSequence.forceCreate(0, new A081290()), DirectSequence.forceCreate(0, new A244160()));
  }

  private A244215(final DirectSequence a081290, final DirectSequence a244160) {
    super(0, n ->
      a244160.a(Z.valueOf(n)).subtract(a244160.a(Z.valueOf(n).subtract(a081290.a(Z.valueOf(n))))));
  }
}
