package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A103187 a(n) = second term in continued fraction of n-th harmonic number.
 * @author Gregory Morse
 */
public class A103187 extends LambdaSequence {

  /** Construct the sequence. */
  public A103187() {
    super(2, n ->
      new Q(Z.ONE).divide(Functions.HARMONIC.q(n).subtract(Functions.HARMONIC.q(n).floor())).floor());
  }
}
