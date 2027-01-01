package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.EditDist;

/**
 * A109380 Levenshtein distance between successive factorials when considered as decimal strings.
 * @author Gregory Morse
 */
public class A109380 extends LambdaSequence {

  /** Construct the sequence. */
  public A109380() {
    super(0, n -> Z.valueOf(EditDist.editDistance(Functions.FACTORIAL.z(n).toString(), Functions.FACTORIAL.z(n + 1).toString())));
  }
}
