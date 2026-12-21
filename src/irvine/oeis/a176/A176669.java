package irvine.oeis.a176;

/**
 * A176669 A triangle of polynomial coefficients:p(x,n)=Sum[(2*k - 1)^n*Binomial[x, k], {k, 0, Infinity}]/2^x.
 * @author Gregory Morse
 */
public class A176669 extends A176667 {

  /** Construct the sequence. */
  public A176669() {
    super(n -> -1, 1);
  }
}
