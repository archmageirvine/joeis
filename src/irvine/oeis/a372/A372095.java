package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007949;
import irvine.oeis.a008.A008336;

/**
 * A372095 a(n) = 3-adic valuation of A008336(3*n).
 * @author Gregory Morse
 */
public class A372095 extends LambdaSequence {

  /** Construct the sequence. */
  public A372095() {
    this(DirectSequence.create(new A007949()), DirectSequence.forceCreate(1, new A008336()));
  }

  private A372095(final DirectSequence a007949, final DirectSequence a008336) {
    super(1, n -> a007949.a(a008336.a(Z.THREE.multiply(n))));
  }
}
