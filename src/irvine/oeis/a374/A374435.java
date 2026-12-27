package irvine.oeis.a374;

/**
 * A374435 Triangle read by rows: T(n, k) = Product_{p in PF(n) difference PF(k)} p, where PF(a) is the set of the prime factors of a.
 * @author Gregory Morse
 */
public class A374435 extends A374434 {

  /** Construct the sequence. */
  public A374435() {
    super((a, b) -> a.divide(a.gcd(b)));
  }
}
