package irvine.oeis.a174;

/**
 * A174946 A symmetrical triangle sequence based on:q=2/12;t(n,m,q)=12*(Binomial[n, m]*(1 - q) + (((n + m + 1)!/(n + 1)!* m!) + ((2*n - m + 1)!/(n + 1)!*(n - m)!))*q).
 * @author Gregory Morse
 */
public class A174946 extends A174945 {

  /** Construct the sequence. */
  public A174946() {
    super(2, true);
  }
}
