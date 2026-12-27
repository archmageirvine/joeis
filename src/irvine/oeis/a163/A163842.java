package irvine.oeis.a163;

/**
 * A163842 Triangle interpolating the swinging factorial (A056040) restricted to odd indices with its binomial transform. Same as interpolating the beta numbers 1/beta(n,n) (A002457) with (A163869). Triangle read by rows, for n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A163842 extends A163771 {

  /** Construct the sequence. */
  public A163842() {
    super(1, true);
  }
}
