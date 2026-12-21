package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007814;
import irvine.oeis.a008.A008336;

/**
 * A371908 a(n) = 2-adic valuation of A008336(2*n).
 * @author Gregory Morse
 */
public class A371908 extends LambdaSequence {

  /** Construct the sequence. */
  public A371908() {
    this(DirectSequence.create(new A007814()), DirectSequence.forceCreate(1, new A008336()));
  }

  private A371908(final DirectSequence a007814, final DirectSequence a008336) {
    super(1, n -> a007814.a(a008336.a(Z.TWO.multiply(n))));
  }
}
