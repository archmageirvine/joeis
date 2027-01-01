package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.EditDist;

/**
 * A248327 Levenshtein distance of n and its reversal in decimal representation, cf. A004086.
 * @author Gregory Morse
 */
public class A248327 extends LambdaSequence {

  /** Construct the sequence. */
  public A248327() {
    super(0, n -> Z.valueOf(EditDist.editDistance(Long.toString(n), Functions.REVERSE.z(n).toString())));
  }
}
