package irvine.oeis.a117;

/**
 * A117823 a(0) = 0, a(1) = 1; for n &gt;= 2, a(n) = a(n-1) + a(n-2) - n if that number is positive and not already in the sequence, otherwise a(n) = a(n-1) + a(n-2) + n.
 * @author Gregory Morse
 */
public class A117823 extends A117821 {

  /** Construct the sequence. */
  public A117823() {
    super(0, 0);
  }
}
