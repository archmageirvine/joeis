package irvine.oeis.a333;

/**
 * A333951 Numbers k such that both k and k+1 are recursive abundant numbers (A333928).
 * @author Gregory Morse
 */
public class A333951 extends A333928 {

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && sigma(1) > 2 * (n + 1);
  }
}
