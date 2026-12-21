package irvine.oeis.a192;

/**
 * A192024 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the double-comb graph \/_\/_\/...\/_\/ with 3n (n&gt;=1) nodes. The entries in row n are the coefficients of the corresponding Wiener polynomial.
 * @author Gregory Morse
 */
public class A192024 extends A192022 {

  /** Construct the sequence. */
  public A192024() {
    super(1, 2);
  }
}
