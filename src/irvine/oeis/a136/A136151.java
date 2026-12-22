package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A136151 Composites n with exactly two distinct prime divisors and of the form n=1+(any prime).
 * @author Gregory Morse
 */
public class A136151 extends FilterSequence {

  /** Construct the sequence. */
  public A136151() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.OMEGA.z(n).equals(Z.valueOf(2)) && n.subtract(1).isProbablePrime());
  }
}
