package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A365639 Numbers k such that k! + k^3 + 1 is prime.
 * @author Gregory Morse
 */
public class A365639 extends FilterSequence {

  /** Construct the sequence. */
  public A365639() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.FACTORIAL.z(n).add(n.pow(3)).add(1).isProbablePrime());
  }
}
