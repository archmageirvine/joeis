package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329204 Number of integers less than n having at least as many totatives as n.
 * @author Gregory Morse
 */
public class A329204 extends LambdaSequence {

  /** Construct the sequence. */
  public A329204() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), k -> (Functions.PHI.z(k)
        .compareTo(Functions.PHI.z(n)) >= 0) ? Z.ONE : Z.ZERO));
  }
}
