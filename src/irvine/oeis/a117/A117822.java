package irvine.oeis.a117;

/**
 * A117822 a(0) = a(1) = 1; for n &gt;= 2, a(n) = a(n-1) + a(n-2) - (n-1) if that number is positive and not already in the sequence, otherwise a(n) = a(n-1) + a(n-2) + (n-1).
 * @author Gregory Morse
 */
public class A117822 extends A117821 {

  /** Construct the sequence. */
  public A117822() {
    super(1, 1);
  }
}
