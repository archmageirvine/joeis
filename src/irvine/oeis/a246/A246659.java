package irvine.oeis.a246;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002426;

/**
 * A246659 a(n) = binomial(n-h,h)*hypergeometric([h-n/2,h-(n-1)/2],[1],4), h = floor(n/4).
 * @author Gregory Morse
 */
public class A246659 extends LambdaSequence {

  private A246659(final A002426 trinomial) {
    super(0, n -> Binomial.binomial(n - n / 4, n / 4).multiply(trinomial.a(n - 2 * (n / 4))));
  }

  /** Construct the sequence. */
  public A246659() {
    this(new A002426());
  }
}
