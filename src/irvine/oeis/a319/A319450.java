package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A319450 Numbers k such that k and k + 1 both have primitive roots.
 * @author Gregory Morse
 */
public class A319450 extends FilterSequence {

  /** Construct the sequence. */
  public A319450() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PHI.z(n).equals(Functions.CARMICHAEL_LAMBDA.z(n)) && Functions.PHI.z(n
        .add(1)).equals(Functions.CARMICHAEL_LAMBDA.z(n.add(1))));
  }
}
