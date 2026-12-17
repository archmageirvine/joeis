package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.PandigitalPairs;

/**
 * A115927 a(n) is the number of k such that k and n*k, taken together, are pandigital.
 * @author Gregory Morse
 */
public class A115927 extends LambdaSequence {

  /** Construct the sequence. */
  public A115927() {
    super(1, n -> Z.valueOf(new PandigitalPairs(n, false).size()));
  }
}
