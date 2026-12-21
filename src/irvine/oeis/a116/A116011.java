package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116011 n+p(n)+p(p(n)) is a square, where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A116011 extends FilterSequence {

  /** Construct the sequence. */
  public A116011() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.add(Functions.PRIME.z(n)).add(Functions.PRIME.z(Functions.PRIME.z(n))).isSquare());
  }
}
