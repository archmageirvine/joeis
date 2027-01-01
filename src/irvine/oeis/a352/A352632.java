package irvine.oeis.a352;

/**
 * A352632 Number of ways to write n as (a+b)*(a+2*b) + c^4 + 2*d^4, where a is a positive integer, and b,c,d are nonnegative integers.
 * @author Gregory Morse
 */
public class A352632 extends A352627 {

  /** Construct the sequence. */
  public A352632() {
    super(1, (a, b) -> (a + 1 + b) * (a + 1 + 2 * b), 2, 0);
  }
}
