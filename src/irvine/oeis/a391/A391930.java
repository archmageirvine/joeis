package irvine.oeis.a391;

import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A391930 Irregular triangle of residues encoded as primorial digits.
 * @author Gregory Morse
 */
public class A391930 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A391930() {
    super(PrimorialResidues::encode);
  }
}
