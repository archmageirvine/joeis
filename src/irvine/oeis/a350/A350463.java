package irvine.oeis.a350;

/**
 * A350463 Table read by rows, T(n, k) = Y(2*n, k, Z(2*n - k)) where Y are the partial Bell polynomials and Z(m) is the list [A126869(j), j=-1..2*m].
 * @author Gregory Morse
 */
public class A350463 extends A350462 {

  /** Construct the sequence. */
  public A350463() {
    super(true);
  }
}
