package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A280262 Numbers n such that A187730(n) &lt; A049559(n).
 * @author Gregory Morse
 */
public class A280262 extends FilterSequence {

  /** Construct the sequence. */
  public A280262() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(Functions.CARMICHAEL_LAMBDA.z(n), n.subtract(1)).compareTo(Functions.GCD.z(n
        .subtract(1), Functions.PHI.z(n))) < 0);
  }
}
