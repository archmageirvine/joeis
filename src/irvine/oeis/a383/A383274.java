package irvine.oeis.a383;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383274 a(n) = Sum_{i,j = 0..n} C(n, i)^2*C(n, j)^2*C(i+j, i)*2^(i+j).
 * @author Gregory Morse
 */
public class A383274 extends LambdaSequence {

  /** Construct the sequence. */
  public A383274() {
    super(0, n -> Integers.SINGLETON.sum(0, n, i -> Binomial.binomial(n, i).square().shiftLeft(i)
      .multiply(Integers.SINGLETON.sum(0, n, j -> Binomial.binomial(n, j).square().shiftLeft(j)
        .multiply(Binomial.binomial(Z.valueOf(i).add(j), i))))));
  }
}
