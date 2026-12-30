package irvine.oeis.a174;

/**
 * A174948 A symmetrical triangle sequence based on:q=1/12;t(n,m,q)=12*(Binomial[n, m]*(1 - q) + (((n + m + 1)!/((n + 1)!* m!)) + ((2*n - m + 1)!/((n + 1)!*(n - m)!)))*q).
 * @author Gregory Morse
 */
public class A174948 extends A174945 {

  /** Construct the sequence. */
  public A174948() {
    super(1, false);
  }
}
