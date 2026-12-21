package irvine.oeis.a176;

/**
 * A176483 Triangle, read by rows, defined by T(n, k) = b(n) - b(k) - b(n-k) + 1, where  b(n) = 5*b(n-1) - 4*b(n-2) + 3*b(n-3) - 2*b(n-4) - b(n-5) and b(0) = 0, b(1) = 1, b(2) = 5, b(3) = 21, b(4) = 88.
 * @author Gregory Morse
 */
public class A176483 extends A176480 {

  /** Construct the sequence. */
  public A176483() {
    super(new long[] {-1, -2, 3, -4, 5}, new long[] {0, 1, 5, 21, 88});
  }
}
