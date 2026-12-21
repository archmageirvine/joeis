package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378136 a(n) = p(2*n*p(n)), where p(x) = least prime &gt; x.
 * @author Gregory Morse
 */
public class A378136 extends LambdaSequence {

  /** Construct the sequence. */
  public A378136() {
    super(0, n ->
      Functions.NEXT_PRIME.z(Z.TWO.multiply(n).multiply(Functions.NEXT_PRIME.z(Z.valueOf(n)))));
  }
}
