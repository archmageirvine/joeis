package irvine.oeis.a014;

/**
 * A014432 a(n) = Sum_{i=1..n-1} a(i)*a(n-1-i), with a(0) = 1, a(1) = 3.
 * @author Sean A. Irvine
 */
public class A014432 extends A014431 {

  /** Construct the sequence. */
  public A014432() {
    super(0, 3);
  }
}
