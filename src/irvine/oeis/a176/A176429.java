package irvine.oeis.a176;

/**
 * A176429 A symmetrical triangle sequence:q=4;c(n,q)=Product[1 - q^i, {i, 1, n}];t(n,m,q)=-Eulerian[n + 1, m] + 2*c(n, q)/(c(m, q)*c(n - m, q)).
 * @author Gregory Morse
 */
public class A176429 extends A176427 {

  /** Construct the sequence. */
  public A176429() {
    super(4);
  }
}
