package irvine.oeis.a360;

import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A360407 Inverse rows of the residue-to-primorial digit permutation.
 * @author Gregory Morse
 */
public class A360407 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A360407() {
    super(PrimorialResidues::decode);
  }
}
