package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A391934 Irregular triangle of arithmetic-derivative residues in primorial base.
 * @author Gregory Morse
 */
public class A391934 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A391934() {
    super((n, k) -> PrimorialResidues.encode(n + 1, Functions.ARD.z(k)));
  }
}
