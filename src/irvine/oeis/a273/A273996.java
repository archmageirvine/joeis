package irvine.oeis.a273;

/**
 * A273996 Number of endofunctions on [n] whose cycle lengths are factorials.
 * @author Gregory Morse
 */
public class A273996 extends A273994 {

  private static boolean isFactorial(final int n) {
    long f = 1;
    for (int k = 2; f < n; ++k) {
      f *= k;
    }
    return f == n;
  }

  /** Construct the sequence. */
  public A273996() {
    super(A273996::isFactorial);
  }
}
