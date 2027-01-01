package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A334832 Numbers whose squarefree part is congruent to 1 (mod 24).
 * @author Gregory Morse
 */
public class A334832 extends FilterSequence {

  /** Construct the sequence. */
  public A334832() {
    super(1, new A000027(), n -> Functions.CORE.z(n).mod(24) == 1);
  }
}
