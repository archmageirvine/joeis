package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352272 Numbers whose squarefree part is congruent to 1 modulo 6.
 * @author Gregory Morse
 */
public class A352272 extends FilterSequence {

  /** Construct the sequence. */
  public A352272() {
    super(1, new A000027(), n -> Functions.CORE.z(n).mod(6) == 1);
  }
}
