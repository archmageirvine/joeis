package irvine.oeis.a014;

/**
 * A014434 a(n) = Sum_{i=0..n-1} a(i) * a(n-i), a(0) = 1, a(1) = 5.
 * @author Sean A. Irvine
 */
public class A014434 extends A014431 {

  /** Construct the sequence. */
  public A014434() {
    super(0, 5);
  }
}
