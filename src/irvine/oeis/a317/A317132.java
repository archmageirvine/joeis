package irvine.oeis.a317;

/**
 * A317132 Number of permutations of [n] whose lengths of increasing runs are factorials.
 * @author Gregory Morse
 */
public class A317132 extends A317128 {

  static boolean isFactorial(final int n) {
    long f = 1;
    for (int k = 2; f < n; ++k) {
      f *= k;
    }
    return f == n;
  }

  /** Construct the sequence. */
  public A317132() {
    super(A317132::isFactorial);
  }
}
