package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A365473 Odd semiprimes p*q such that A000120(p)*A000120(q) = A000120(p*q).
 * @author Gregory Morse
 */
public class A365473 extends FilterSequence {

  /** Construct the sequence. */
  public A365473() {
    super(1, new A001358(), n -> {
      if (n.isEven()) {
        return false;
      }
      final Z p = Functions.LPF.z(n);
      return p.bitCount() * n.divide(p).bitCount() == n.bitCount();
    });
  }
}
