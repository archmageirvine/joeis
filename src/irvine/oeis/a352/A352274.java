package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352274 Numbers whose squarefree part is congruent to 1 modulo 6 or 3 modulo 18.
 * @author Gregory Morse
 */
public class A352274 extends FilterSequence {

  /** Construct the sequence. */
  public A352274() {
    super(1, new A000027(), n -> {
      final long r = Functions.CORE.z(n).mod(18);
      return r % 6 == 1 || r == 3;
    });
  }
}
