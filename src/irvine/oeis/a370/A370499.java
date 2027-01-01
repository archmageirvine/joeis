package irvine.oeis.a370;

import irvine.math.function.Functions;

/**
 * A370499 a(1) = 1, a(2) = 20; for n &gt; 2, a(n) is smallest unused number such that a(n) is coprime to a(n-1), sopfr(a(n)) is coprime to sopfr(a(n-1)), Omega(a(n)) does not equal Omega(a(n-1)), the string length of a(n) does not equal the string length of a(n-1), and a(n) has no digit in common with a(n-1), where sopfr(k) is the sum of the primes dividing k, with repetition.
 * @author Gregory Morse
 */
public class A370499 extends A370497 {

  /** Construct the sequence. */
  public A370499() {
    super(20);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.DIGIT_LENGTH.i(last) != Functions.DIGIT_LENGTH.i(k) && (Functions.SYNDROME.i(last) & Functions.SYNDROME.i(k)) == 0 && super.accept(n, older, last, k);
  }
}
