package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A382750 If k appears, 9*k does not.
 * @author Gregory Morse
 */
public class A382750 extends FilterSequence {

  /** Construct the sequence. */
  public A382750() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.VALUATION.z(n, Z.THREE).mod(Z.FOUR).compareTo(Z.TWO) < 0);
  }
}
