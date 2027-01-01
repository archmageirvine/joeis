package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002808;

/**
 * A364286 Composite numbers k for which A324644(k)/A324198(k) = 2.
 * @author Gregory Morse
 */
public class A364286 extends FilterSequence {

  protected A364286(final Sequence seq, final int ratio) {
    super(1, seq, n -> {
      final Z e = Functions.PRIMORIAL_BASE_EXP.z(n);
      return e.gcd(Functions.SIGMA1.z(n)).equals(e.gcd(n).multiply(ratio));
    });
  }

  /** Construct the sequence. */
  public A364286() {
    this(new A002808(), 2);
  }
}
