package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A388028 Numbers k for which A003961(k) &gt; 2*k and A003961(k)-2*k OR A003961(k)-sigma(k) = A003961(k)-2*k, where OR is bitwise-or (A003986), and A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A388028 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A388028() {
    super(1, 1, new A003961(), (k, s) -> {
      final Z d = s.subtract(2L * k);
      return d.signum() > 0 && d.or(s.subtract(Functions.SIGMA1.z(k))).equals(d);
    });
  }
}
