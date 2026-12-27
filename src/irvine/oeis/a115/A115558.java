package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115558 a(n) is the square root of A115557(n).
 * @author Gregory Morse
 */
public class A115558 extends FilterSequence {

  /** Construct the sequence. */
  public A115558() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, Functions.SIGMA.z(1, n.square())).equals(Functions.SIGMA.z(1,
        Functions.SIGMA.z(0, n.square()))));
  }
}
