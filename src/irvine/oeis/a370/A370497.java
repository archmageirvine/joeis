package irvine.oeis.a370;

import irvine.math.function.Functions;

/**
 * A370497 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is smallest unused number such that a(n) is coprime to a(n-1), sopfr(a(n)) is coprime to sopfr(a(n-1)), and Omega(a(n)) does not equal Omega(a(n-1)), where sopfr(k) is the sum of the primes dividing k, with repetition.
 * @author Gregory Morse
 */
public class A370497 extends A370496 {

  /** Construct the sequence. */
  public A370497() {
    this(2);
  }

  protected A370497(final int second) {
    super(second);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.BIG_OMEGA.i(last) != Functions.BIG_OMEGA.i(k) && super.accept(n, older, last, k);
  }
}
