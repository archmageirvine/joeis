package irvine.oeis.a176;

/**
 * A176428 A symmetrical triangle sequence:q=3;c(n,q)=Product[1 - q^i, {i, 1, n}];t(n,m,q)=-Eulerian[n + 1, m] + 2*c(n, q)/(c(m, q)*c(n - m, q)).
 * @author Gregory Morse
 */
public class A176428 extends A176427 {

  /** Construct the sequence. */
  public A176428() {
    super(3);
  }
}
