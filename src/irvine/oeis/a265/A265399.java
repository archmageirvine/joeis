package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A265399 Repeatedly perform x^2 -&gt; x+1 reduction for polynomial (with nonnegative integer coefficients) encoded in prime factorization of n, until the polynomial is at most degree 1.
 * @author Gregory Morse
 */
public class A265399 extends LambdaSequence {

  /** Construct the sequence. */
  public A265399() {
    this(DirectSequence.forceCreate(1, new A265752()), DirectSequence.forceCreate(1, new A265753()));
  }

  private A265399(final DirectSequence a265752, final DirectSequence a265753) {
    super(1, n ->
      Z.TWO.pow(a265752.a(Z.valueOf(n))).multiply(Z.THREE.pow(a265753.a(Z.valueOf(n)))));
  }
}
