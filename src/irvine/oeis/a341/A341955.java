package irvine.oeis.a341;

/**
 * A341955 G.f. B(x) satisfies: B(x) = 1/((1-x*A(x))*(1-x*C(x)^3)) such that A(x) = 1/((1-x*B(x)^2)*(1-x*C(x)^3)) and C(x) = 1/((1-x*A(x))*(1-x*B(x)^2)) are the g.f.s of A341954 and A341956, respectively.
 * @author Gregory Morse
 */
public class A341955 extends A341954 {

  /** Construct the sequence. */
  public A341955() {
    super(1);
  }
}
