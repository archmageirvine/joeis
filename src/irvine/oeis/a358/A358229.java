package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A358229 Numbers k such that A276086(k) mod A003415(k) is an even number, where A003415 is the arithmetic derivative and A276086 is the primorial base exp-function.
 * derivative and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A358229 extends FilterSequence {

  /** Construct the sequence. */
  public A358229() {
    super(1, new A000027(), n -> n.compareTo(Z.ONE) > 0 && Functions.PRIMORIAL_BASE_EXP.z(n).mod(Functions.ARD.z(n)).isEven());
  }
}
