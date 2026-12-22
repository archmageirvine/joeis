package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a046.A046951;
import irvine.oeis.a055.A055210;

/**
 * A403059 Number of numbers k &lt; n not dividing n such that n/gcd(n,k) is a square.
 * @author Gregory Morse
 */
public class A403059 extends LambdaSequence {

  /** Construct the sequence. */
  public A403059() {
    this(DirectSequence.create(new A046951()), DirectSequence.forceCreate(1, new A055210()));
  }

  private A403059(final DirectSequence a046951, final DirectSequence a055210) {
    super(1, n -> a055210.a(Z.valueOf(n)).subtract(a046951.a(Z.valueOf(n))));
  }
}
