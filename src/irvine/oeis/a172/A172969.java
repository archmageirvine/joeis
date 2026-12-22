package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A172969 Numbers k such that 3*A000005(k) = 2*A000005(k+1).
 * @author Gregory Morse
 */
public class A172969 extends FilterSequence {

  /** Construct the sequence. */
  public A172969() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).multiply(3).equals(Functions.SIGMA.z(0, n.add(1)).multiply(2)));
  }
}
