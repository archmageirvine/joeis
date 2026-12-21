package irvine.oeis.a242;

/**
 * A242574 a(n) = [x^n] G(n,x) where G(n,x) is the n-th iteration of G(1,x) = x/(1-x+x^2), so that G(n,x) = G(n-1, G(1,x)) with G(0,x)=x.
 * @author Gregory Morse
 */
public class A242574 extends A242573 {

  /** Construct the sequence. */
  public A242574() {
    super(0);
  }
}
