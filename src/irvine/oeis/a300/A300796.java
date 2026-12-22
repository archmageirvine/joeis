package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SigmaFilterSequence;

/**
 * A300796 Numbers x whose 10's complements y have the same sum of divisors of x, with x &lt;&gt; y.
 * @author Gregory Morse
 */
public class A300796 extends SigmaFilterSequence {

  @Override
  protected boolean accept(final long k, final long sigma, final long sopf) {
    final Z complement = Z.TEN.pow(Long.toString(k).length()).subtract(k);
    return !complement.equals(Z.valueOf(k)) && Functions.SIGMA1.z(complement).equals(Z.valueOf(sigma));
  }

  /** Construct the sequence. */
  public A300796() {
    super(false);
  }
}
