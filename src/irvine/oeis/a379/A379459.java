package irvine.oeis.a379;

/**
 * A379459 Array read by downward antidiagonals: A(n,k) = A(n-1,k+1) + 2*(k+1)!*Sum_{j=0..k} A(n-1,j)/j! with A(0,k) = 2*(k+1)!, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A379459 extends A379458 {

  /** Construct the sequence. */
  public A379459() {
    super(true);
  }
}
