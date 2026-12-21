package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A356453 Numbers k such that 2*k^2 is not in A014567; complement of A356449.
 * @author Gregory Morse
 */
public class A356453 extends FilterSequence {

  /** Construct the sequence. */
  public A356453() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(n, Functions.SIGMA.z(1, n.pow(2).multiply(2))).compareTo(Z.valueOf(1)) > 0);
  }
}
