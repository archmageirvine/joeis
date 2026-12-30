package irvine.oeis.a379;

/**
 * A379442 a(1) = 1, a(2) = 2, for a(n) &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) such that the exponents of each distinct prime factor of a(n-1) differ by one from those of the same prime factors of a(n), while the exponents of each distinct prime factor of a(n) differ by one from those of the same prime factors of a(n-1).
 * @author Gregory Morse
 */
public class A379442 extends A379440 {

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return super.accept(n, older, last, k) && different(last, k);
  }
}
