package irvine.oeis.a176;

/**
 * A176863 A triangle sequence from coefficients of an infinite sum polynomial: p(x,n)=Sum[(n - k - 1)^n*Binomial[x, k], {k, 0, Infinity}]/2^(x - n).
 * @author Gregory Morse
 */
public class A176863 extends A176667 {

  /** Construct the sequence. */
  public A176863() {
    super(n -> 2 * (n - 1), -1);
  }
}
