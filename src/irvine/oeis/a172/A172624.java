package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A172624 Numbers k such that 2*A000005(k) = 3*A000005(k+1).
 * @author Gregory Morse
 */
public class A172624 extends FilterSequence {

  /** Construct the sequence. */
  public A172624() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).multiply(2).equals(Functions.SIGMA.z(0, n.add(1)).multiply(3)));
  }
}
