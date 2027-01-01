package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.EditDist;

/**
 * A106432 Levenshtein distance between successive powers of 2 in decimal representation.
 * @author Gregory Morse
 */
public class A106432 extends LambdaSequence {

  /** Construct the sequence. */
  public A106432() {
    super(0, n -> Z.valueOf(EditDist.editDistance(Z.ONE.shiftLeft(n).toString(), Z.ONE.shiftLeft(n + 1).toString())));
  }
}
