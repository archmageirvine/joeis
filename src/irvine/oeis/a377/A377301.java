package irvine.oeis.a377;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377301 G.f.: Sum_{k&gt;=1} k * x^(k*(4*k-3)) / (1 - x^k).
 * @author Gregory Morse
 */
public class A377301 extends LambdaSequence {

  /** Construct the sequence. */
  public A377301() {
    super(1, n ->
      Integers.SINGLETON.sumdiv(n, k -> (Z.valueOf(n).compareTo(Z.FOUR.multiply(k).multiply(Z.valueOf(k)
        .subtract(1))) > 0) ? Z.valueOf(k) : Z.ZERO));
  }
}
