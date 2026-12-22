package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A172154 Numbers k such that 24*k+-5 are both prime.
 * @author Gregory Morse
 */
public class A172154 extends FilterSequence {

  /** Construct the sequence. */
  public A172154() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(24).subtract(5).isProbablePrime() && n.multiply(24).add(5).isProbablePrime());
  }
}
