package irvine.oeis.a379;

/**
 * A379440 a(1) = 1, a(2) = 2, for a(n) &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) such that the exponents of each distinct prime factor of a(n) differ by one from those of the same prime factors of a(n-1).
 * @author Gregory Morse
 */
public class A379440 extends A379248 {

  @Override
  protected boolean allowed(final int delta) {
    return Math.abs(delta) == 1;
  }
}
