package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.oeis.a001.A001615;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366795 a(n) = A344695(A005940(1+n)), where A344695(n) = gcd(psi(n), sigma(n)), and A005940 is the Doudna sequence.
 * sequence.
 * @author Gregory Morse
 */
public class A366795 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366795() {
    this(new A001615());
  }

  private A366795(final A001615 psi) {
    super(0, new A005940(), v -> psi.a(v).gcd(Functions.SIGMA1.z(v)));
  }
}
