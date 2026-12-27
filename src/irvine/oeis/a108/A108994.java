package irvine.oeis.a108;

/**
 * A108994 Third diagonal of triangle A108990, in which the g.f. of row n, R_n(x), satisfies: [x^k] R_{n+1}(x) = [x^k] (1 + x*R_n(x))^(n+1) for k=0..n+1.
 * @author Gregory Morse
 */
public class A108994 extends A108991 {

  /** Construct the sequence. */
  public A108994() {
    super(2);
  }
}
