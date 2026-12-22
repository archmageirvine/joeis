package irvine.oeis.a129;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A129099 a(n) = Sum_{k=2^(n-1)..2^n-1} A129095(k) for n&gt;=1.
 * @author Gregory Morse
 */
public class A129099 extends LambdaSequence {

  /** Construct the sequence. */
  public A129099() {
    this(DirectSequence.forceCreate(1, new A129095()));
  }

  private A129099(final DirectSequence a129095) {
    super(1, n ->
      Integers.SINGLETON.sum(Z.TWO.pow(Z.valueOf(n).subtract(1)).longValueExact(), Z.ONE.shiftLeft(n)
        .subtract(1).longValueExact(), k -> a129095.a(Z.valueOf(k))));
  }
}
