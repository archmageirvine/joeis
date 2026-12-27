package irvine.oeis.a174;

/**
 * A174412 A product triangle sequence based on:a=3;f(n, a) = f(n - 1, a) + a*f(n - 2, a); c(n,a)=If[n == 0, 1, Product[f(i, a)*f(i + 1, a), {i, 1, n}]]; t(n,m,a)=If[Floor[n/2] &gt;= m, c(n, a)/c(n - m, a), c(n, a)/c(m, a)].
 * @author Gregory Morse
 */
public class A174412 extends A174410 {
  /** Construct the sequence. */
  public A174412() {
    super(3);
  }
}
