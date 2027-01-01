package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A090778 Numbers k such that phi(k) divides k*(k - phi(k)).
 * @author Gregory Morse
 */
public class A090778 extends FilterSequence {

  /** Construct the sequence. */
  public A090778() {
    super(1, new A000027(), n -> {
      final long k = n.longValueExact();
      final long phi = Functions.PHI.l(k);
      return k % (phi / Functions.GCD.l(k, phi)) == 0;
    });
  }
}
