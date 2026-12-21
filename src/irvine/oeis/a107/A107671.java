package irvine.oeis.a107;

/**
 * A107671 Triangular matrix T, read by rows, that satisfies: T = D + SHIFT_LEFT(T^3), where SHIFT_LEFT shifts each row 1 place to the left and D is the diagonal matrix {1, 2, 3, ...}.
 * @author Gregory Morse
 */
public class A107671 extends A107667 {

  /** Construct the sequence. */
  public A107671() {
    super(3);
  }
}
