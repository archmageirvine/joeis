package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A308060 G.f. A(x) satisfies: A(x) = x * exp(Sum_{i&gt;=1} Sum_{j&gt;=1} (-1)^(j+1)*A(x^(i*j))/j).
 * @author Gregory Morse
 */
public class A308060 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A308060() {
    super(1, 1, 1, false, Substitution.IDENTITY, k -> (k & 1) == 0
      ? Functions.SIGMA1.z(k).subtract(Functions.SIGMA1.z(k / 2).multiply2())
      : Functions.SIGMA1.z(k));
  }
}
