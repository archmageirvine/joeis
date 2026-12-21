package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A316100 Numbers k such that k is deficient but k+1 is abundant, that is, a deficient number followed by an abundant number.
 * @author Gregory Morse
 */
public class A316100 extends FilterSequence {

  /** Construct the sequence. */
  public A316100() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA.z(1, n).compareTo(n.multiply(2)) < 0) && (Functions.SIGMA.z(1, n.add(1))
        .compareTo(n.add(1).multiply(2)) > 0));
  }
}
