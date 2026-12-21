package irvine.oeis.a176;

/**
 * A176482 Triangle, read by rows, defined by T(n, k) = b(n) - b(k) - b(n-k) + 1 (see formula section for recurrence for b(n)).
 * @author Gregory Morse
 */
public class A176482 extends A176480 {

  /** Construct the sequence. */
  public A176482() {
    super(new long[] {-1, 2, -3, 4}, new long[] {0, 1, 4, 13});
  }
}
