package irvine.oeis.a072;

/**
 * A072333 Largest eigenvalue, rounded to the nearest integer, of a rank n matrix of 1..n^2 filled successively along rows.
 * @author Gregory Morse
 */
public class A072333 extends A072332 {

  @Override
  protected long entry(final int n, final int i, final int j) {
    return (long) n * i + j + 1;
  }
}
