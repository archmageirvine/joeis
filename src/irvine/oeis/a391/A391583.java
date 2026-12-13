package irvine.oeis.a391;

/**
 * A391583 a(n) is the value of A280500(n*k, k) for the third odd number k for which this value is not zero, where A280500 implements the carryless base-2 division, and returns 0 if the division leaves nonzero remainder.
 * @author Gregory Morse
 */
public class A391583 extends A391570 {

  /** Construct the sequence. */
  public A391583() {
    super(3, true, true);
  }
}
