package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A257762 Numbers n with property that A062234(n) = A062234(n+1).
 * @author Gregory Morse
 */
public class A257762 extends FilterSequence {

  /** Construct the sequence. */
  public A257762() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(2).subtract(Functions.PRIME.z(n.add(1))).equals(Functions.PRIME.z(n
        .add(1)).multiply(2).subtract(Functions.PRIME.z(n.add(2)))));
  }
}
