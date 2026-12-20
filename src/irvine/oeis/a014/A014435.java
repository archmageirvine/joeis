package irvine.oeis.a014;

/**
 * A014435 a(n) = Sum_{i=0..n-1} a(i)*a(n-i) with a(0)=1, a(1)=6.
 * @author Sean A. Irvine
 */
public class A014435 extends A014431 {

  /** Construct the sequence. */
  public A014435() {
    super(0, 6);
  }
}
