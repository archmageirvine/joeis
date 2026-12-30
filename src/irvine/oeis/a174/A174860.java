package irvine.oeis.a174;

/**
 * A174860 A triangle sequence of polynomial coefficients:p(x,n)=Sum[Eulerian[n+1, k]*(-x)^k*Sum[StirlingS2[n, m]*x^m, {m, 0, n - k}], {k, 0, n}].
 * @author Gregory Morse
 */
public class A174860 extends A174859 {

  /** Construct the sequence. */
  public A174860() {
    super(true);
  }
}
