package irvine.oeis.a391;

/**
 * A391571 a(n) is the value of A280500(n*k, k) for the smallest odd k &gt; 1 for which this value is not zero, where A280500 implements the carryless base-2 division, and returns 0 if the division leaves nonzero remainder.
 * @author Gregory Morse
 */
public class A391571 extends A391570 {

  /** Construct the sequence. */
  public A391571() {
    super(2, true, true);
  }
}
