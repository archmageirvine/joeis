package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A285388 a(n) = numerator of ((1/n) * Sum_{k=0..n^2-1} binomial(2k,k)/4^k).
 * @author Gregory Morse
 */
public class A285388 extends LambdaSequence {

  /** Construct the sequence. */
  public A285388() {
    super(1, n ->
      new Q(Z.TWO).pow(Z.ONE.subtract(Z.valueOf(n).square().multiply(2)).longValueExact()).multiply(n)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).square().multiply(2), Z.valueOf(n).square())).num());
  }
}
