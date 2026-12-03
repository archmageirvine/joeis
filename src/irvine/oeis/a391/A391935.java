package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A391935 Irregular triangle of residues of A276086(k) in primorial base.
 * @author Gregory Morse
 */
public class A391935 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A391935() {
    super((n, k) -> PrimorialResidues.encode(n + 1, Functions.PRIMORIAL_BASE_EXP.z(k)));
  }
}
