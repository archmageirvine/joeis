package irvine.oeis.a242;

/**
 * A242575 a(n) = [x^n] G(n+1,x) where G(n,x) is the n-th iteration of G(1,x) = x/(1-x+x^2), so that G(n+1,x) = G(n, G(1,x)) with G(0,x)=x.
 * @author Gregory Morse
 */
public class A242575 extends A242573 {

  /** Construct the sequence. */
  public A242575() {
    super(1);
  }
}
