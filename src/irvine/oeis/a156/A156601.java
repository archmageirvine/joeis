package irvine.oeis.a156;

/**
 * A156601 Triangle T(n, k, m) = t(n, m)/(t(k, m)*t(n-k, m)), where t(n, k) = Product_{j=1..n} p(j, k+1), p(n, x) = Sum_{j=0..n} (-1)^j*A053122(n, j)*x^j, and m = 7, read by rows.
 * @author Gregory Morse
 */
public class A156601 extends A156599 {

  /** Construct the sequence. */
  public A156601() {
    super(7);
  }
}
