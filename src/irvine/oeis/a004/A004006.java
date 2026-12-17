package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A004006 a(n) = C(n,1) + C(n,2) + C(n,3), or n*(n^2 + 5)/6.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A004006 extends LambdaSequence {

  /** Construct the sequence. */
  public A004006() {
    super(0, n -> Z.valueOf(n).square().add(5).multiply(n).divide(6));
  }
}
