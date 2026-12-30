package irvine.oeis.a101;

/**
 * A101319 a(1) = 1; a(n) = (largest odd divisor of a(n-1))th smallest positive integer not yet in the sequence.
 * @author Gregory Morse
 */
public class A101319 extends A101267 {

  @Override
  protected int rank(final int n) {
    return n == 1 ? 1 : term(n - 1) >>> Integer.numberOfTrailingZeros(term(n - 1));
  }
}
